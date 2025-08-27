package braizom.atm_uml.inputs;

import braizom.atm_uml.exceptions.ConnectionError;
import braizom.atm_uml.exceptions.TooManyAttemptsException;
import braizom.atm_uml.main.ATMError;
import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.util.Authenticator;
import braizom.atm_uml.util.Status;
import braizom.atm_uml.util.StatusSubscriber;

import java.util.ArrayList;

public class Keypad  implements StatusSubscriber {
    private Status status;

    public Keypad() {
        this.status = Status.INIT;
    }

    private final ArrayList<Integer> keyCode = new ArrayList<>(4);

    public int getCodeSize(){
        return keyCode.size();
    }

    public void addDigit(int digit) {

        if (keyCode.size() == 4) {
            ATMMain.log("No more space");
            return;
        }
        ATMMain.log("Pressed " + digit);
        keyCode.add(digit);

        if(status == Status.CARD_CODE) {
            ATMMain.askForCode();
        }
        else if (status == Status.WITHDRAW_CHOICE) {
            ATMMain.withdrawCustom();
        }
    }

    public void delete() {
        ATMMain.log("Pressed Delete");
        switch (this.status){
            case CARD_CODE, MAIN_MENU:
                ATMMain.takeCard();
                break;
            case BALANCE, WITHDRAW:
                ATMMain.menuScreen();
                break;
            default:
        }
    }

    public void clear() {
        keyCode.clear();

        if(status == Status.CARD_CODE) {
            ATMMain.askForCode();
        }
    }

    private int getKeyCode(){
        int result = 0;

        for (int digit : keyCode) {
            result = result * 10 + digit;
        }

        ATMMain.log("    Card code = " + result);
        return result;
    }

    public void validate() {
        ATMMain.log("Pressed Validate");

        int code = getKeyCode();
        keyCode.clear();

        switch (status) {
            case CARD_CODE:
                try{
                    if(Authenticator.authenticate(code)) {
                        ATMMain.menuScreen();
                    }
                    else{
                        ATMError.invalidCardCode();
                    }
                }
                catch(ConnectionError e) {
                    ATMError.fatalError();
                }
                catch (TooManyAttemptsException e) {
                    ATMError.tooManyAttempts();
                }

                break;
            case WITHDRAW_CHOICE:
                ATMMain.withdrawAmount(code);
                break;
            default:
        }
    }

    public String getEnteredAmount() {
        if(keyCode.isEmpty()) {
            return "";
        }

        return "" + getKeyCode();
    }

    @Override
    public void statusChanged(Status status){
        this.status = status;
        if(status != Status.CARD_CODE && status != Status.WITHDRAW_CHOICE) {
            this.clear();
        }
    }
}
