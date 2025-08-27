package braizom.atm_uml.controllers;

import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.inputs.*;
import braizom.atm_uml.outputs.CashDispenser;
import braizom.atm_uml.outputs.ReceiptPrinter;
import braizom.atm_uml.util.Tuple;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ImageInput;

public class ATMController {
    private static String title;
    private static String title1;
    private static Tuple<String, Runnable>[] options;
    private static CardReader cardReader;
    private static CashDispenser cashDispenser;
    private static ReceiptPrinter receiptPrinter;
    private static Keypad keypad;

    @FXML
    private Label windowTitle;
    @FXML
    private Label windowTitle1;
    @FXML
    private Label option0;
    @FXML
    private Label option1;
    @FXML
    private Label option2;
    @FXML
    private Label option3;
    @FXML
    private Label option4;
    @FXML
    private Label option5;

    @FXML
    private Button printer;
    @FXML
    private Button dispenser;
    @FXML
    private Button reader;

    public static void setScreenContents(String title, String title1) {
        ATMController.title = title;
        ATMController.title1 = title1;
    }

    public static void setScreenOptions(Tuple<String, Runnable>[] options) {
        ATMController.options = options;
    }

    public static void setHardware(CardReader cardReader, CashDispenser cashDispenser, ReceiptPrinter receiptPrinter, Keypad keypad) {
        ATMController.cardReader = cardReader;
        ATMController.cashDispenser = cashDispenser;
        ATMController.receiptPrinter = receiptPrinter;
        ATMController.keypad = keypad;
    }

    private void setLabelsText(){
        if(options[0] != null) {
            option0.setText(options[0].first());
        }
        else{
            option0.setText("");
        }

        if(options[1] != null) {
            option1.setText(options[1].first());
        }
        else{
            option1.setText("");
        }

        if(options[2] != null) {
            option2.setText(options[2].first());
        }
        else{
            option2.setText("");
        }

        if(options[3] != null) {
            option3.setText(options[3].first());
        }
        else{
            option3.setText("");
        }

        if(options[4] != null) {
            option4.setText(options[4].first());
        }
        else{
            option4.setText("");
        }

        if(options[5] != null) {
            option5.setText(options[5].first());
        }
        else{
            option5.setText("");
        }

        windowTitle.setText(title);
        windowTitle1.setText(title1);
    }

    public void initialize() {
        setLabelsText();

        ((ImageInput) reader.getEffect()).setSource(cardReader.getImage());
        reader.setCursor(cardReader.getCursor());

        ((ImageInput) dispenser.getEffect()).setSource(cashDispenser.getImage());
        dispenser.setCursor(cashDispenser.getCursor());

        ((ImageInput) printer.getEffect()).setSource(receiptPrinter.getImage());
        printer.setCursor(receiptPrinter.getCursor());
    }

    private void onClickOp(int option){
        ATMMain.log("Pressed Option " + option);
        if(options[option] != null) {
            options[option].second().run();
        }
    }

    @FXML
    protected void onClickOp0(){
        onClickOp(0);
    }
    @FXML
    protected void onClickOp1(){
        onClickOp(1);
    }
    @FXML
    protected void onClickOp2(){
        onClickOp(2);
    }
    @FXML
    protected void onClickOp3(){
        onClickOp(3);
    }
    @FXML
    protected void onClickOp4(){
        onClickOp(4);
    }
    @FXML
    protected void onClickOp5(){
        onClickOp(5);
    }

    @FXML
    protected void onClick0(){
        keypad.addDigit(0);
    }
    @FXML
    protected void onClick1(){
        keypad.addDigit(1);
    }
    @FXML
    protected void onClick2(){
        keypad.addDigit(2);
    }
    @FXML
    protected void onClick3(){
        keypad.addDigit(3);
    }
    @FXML
    protected void onClick4(){
        keypad.addDigit(4);
    }
    @FXML
    protected void onClick5(){
        keypad.addDigit(5);
    }
    @FXML
    protected void onClick6(){
        keypad.addDigit(6);
    }
    @FXML
    protected void onClick7(){
        keypad.addDigit(7);
    }
    @FXML
    protected void onClick8(){
        keypad.addDigit(8);
    }
    @FXML
    protected void onClick9(){
        keypad.addDigit(9);
    }

    @FXML
    protected void onClickDel(){
        keypad.delete();
    }
    @FXML
    protected void onClickClr(){
        keypad.clear();
    }
    @FXML
    protected void onClickVal(){
        keypad.validate();
    }

    @FXML
    protected void onClickCard(){
        cardReader.toggle();
    }
    @FXML
    protected void onClickDispenser(){
        cashDispenser.toggle();
    }
    @FXML
    protected void onClickPrint(){
        receiptPrinter.toggle();
    }
}