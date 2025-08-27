package braizom.atm_uml.main;

import braizom.atm_uml.ATMApplication;
import braizom.atm_uml.controllers.ErrorController;
import braizom.atm_uml.inputs.CardReader;
import braizom.atm_uml.outputs.CashDispenser;
import braizom.atm_uml.outputs.DisplayErrorScreen;
import braizom.atm_uml.outputs.ReceiptPrinter;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ATMError {
    private ATMError() {}

    private static final String RETURN = "Return";

    private static Stage stage;
    private static CardReader cardReader;

    public static void loadErrorScreen() {
        DisplayErrorScreen.loadDisplay();

        try {
            Scene scene = new Scene(new FXMLLoader(ATMApplication.class.getResource("Error.fxml")).load(), 870, 750);
            stage.setTitle("ATM");
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            ATMMain.log("Error loading error screen " + e.getMessage());
            System.exit(1);
        }

        DisplayErrorScreen.resetDisplay();
    }

    public static void boot(Stage stage, CardReader cardReader, CashDispenser cashDispenser, ReceiptPrinter receiptPrinter) {
        ATMError.stage = stage;
        ATMError.cardReader = cardReader;

        ErrorController.setHardware(cardReader, cashDispenser, receiptPrinter);
    }

    public static void fatalError() {
        DisplayErrorScreen.putTitles("", "FATAL ERROR");

        loadErrorScreen();
    }

    public static void noMoreStock() {
        DisplayErrorScreen.putTitles("", "No more stock");

        loadErrorScreen();
    }

    public static void invalidAmount(String message) {
        DisplayErrorScreen.putTitles("", message);

        DisplayErrorScreen.setOption(RETURN, ATMMain::menuScreen);

        loadErrorScreen();
    }

    public static void invalidCardCode() {
        DisplayErrorScreen.putTitles("", "Invalid card code");

        DisplayErrorScreen.setOption(RETURN, ATMMain::askForCode);

        loadErrorScreen();
    }

    public static void tooManyAttempts() {
        DisplayErrorScreen.putTitles("", "Too many attempts");

        DisplayErrorScreen.setOption(RETURN, ATMMain::startScreen);
        cardReader.retainCard();

        loadErrorScreen();
    }
}
