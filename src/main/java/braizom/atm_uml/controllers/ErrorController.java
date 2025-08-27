package braizom.atm_uml.controllers;

import braizom.atm_uml.inputs.CardReader;
import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.outputs.CashDispenser;
import braizom.atm_uml.outputs.ReceiptPrinter;
import braizom.atm_uml.util.Tuple;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ImageInput;

public class ErrorController {
    private static String title;
    private static String title1;
    private static Tuple<String, Runnable> errorOption;
    private static CardReader errorCardReader;
    private static CashDispenser errorCashDispenser;
    private static ReceiptPrinter errorReceiptPrinter;

    @FXML
    private Label errorTitle;
    @FXML
    private Label errorTitle1;

    @FXML
    private Label errorOption5;

    @FXML
    private Button errorReader;
    @FXML
    private Button errorPrinter;
    @FXML
    private Button errorDispenser;

    public static void setScreenContents(String title, String title1) {
        ErrorController.title = title;
        ErrorController.title1 = title1;
    }

    public static void setScreenOption(Tuple<String, Runnable> option) {
        ErrorController.errorOption = option;
    }

    public static void setHardware(CardReader cardReader, CashDispenser cashDispenser, ReceiptPrinter receiptPrinter) {
        ErrorController.errorCardReader = cardReader;
        ErrorController.errorCashDispenser = cashDispenser;
        ErrorController.errorReceiptPrinter = receiptPrinter;
    }

    public void initialize() {
        if(errorOption != null) {
            errorOption5.setText(errorOption.first());
        }
        else{
            errorOption5.setText("");
        }

        errorTitle.setText(title);
        errorTitle1.setText(title1);

        ((ImageInput) errorReader.getEffect()).setSource(errorCardReader.getImage());
        errorReader.setCursor(errorCardReader.getCursor());

        ((ImageInput) errorDispenser.getEffect()).setSource(errorCashDispenser.getImage());
        errorDispenser.setCursor(errorCashDispenser.getCursor());

        ((ImageInput) errorPrinter.getEffect()).setSource(errorReceiptPrinter.getImage());
        errorPrinter.setCursor(errorReceiptPrinter.getCursor());
    }

    @FXML
    protected void onClickOp5(){
        ATMMain.log("Pressed Error Option");
        if(errorOption != null) {
            errorOption.second().run();
        }
    }
}
