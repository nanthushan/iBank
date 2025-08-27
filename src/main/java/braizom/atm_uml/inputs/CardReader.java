package braizom.atm_uml.inputs;

import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.util.GraphicalToggler;
import braizom.atm_uml.util.Status;
import braizom.atm_uml.util.StatusSubscriber;

public class CardReader extends GraphicalToggler implements StatusSubscriber {
    private Status status;

    public CardReader() {
        super("img/CardReader.png",
                "img/CardReaderInput.png");
        status = Status.INIT;
    }

    public void retainCard(){
        init = true;
    }

    @Override
    public void toggle() {
        switch(status){
            case INIT:
                init = !init;
                ATMMain.askForCode();
                break;
            case TAKE_CARD:
                init = !init;
                ATMMain.startScreen();
                break;
            default:
        }
    }

    @Override
    public void statusChanged(Status status){
        this.status = status;
    }
}
