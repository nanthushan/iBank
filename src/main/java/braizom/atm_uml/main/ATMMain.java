package braizom.atm_uml.main;

import braizom.atm_uml.ATMApplication;
import braizom.atm_uml.controllers.ATMController;
import braizom.atm_uml.exceptions.ConnectionError;
import braizom.atm_uml.exceptions.InvalidAmountException;
import braizom.atm_uml.inputs.*;
import braizom.atm_uml.outputs.*;
import braizom.atm_uml.util.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.logging.*;

public class ATMMain {
    private ATMMain() {}

    private static int stock = 100000;
    private static Status status;
    private static Stage stage;
    private static final Logger logger = Logger.getLogger(ATMMain.class.getName());
    private static final CashDispenser cashDispenser = new CashDispenser();
    private static final ReceiptPrinter receiptPrinter = new ReceiptPrinter();
    private static final Keypad keypad = new Keypad();
    private static final StatusSubscriber[] statusSubscribers =
            new StatusSubscriber[]{new CardReader(), cashDispenser, receiptPrinter, keypad};

    private static void setupLogger(){
        try {
            Handler fh = new FileHandler("run.log");
            fh.setFormatter(new ATMFormatter());
            logger.addHandler(fh);
        } catch (IOException e) {
            ATMError.fatalError();
        }

        logger.setLevel(Level.FINE);
        logger.fine("Logger initialized");
    }

    public static void log(String message) {
        logger.fine(message);
    }

    public static void loadScreen(Status status) {
        updateStatus(status);
        DisplayScreen.loadDisplay();
        ATMMain.status = status;

        try {
            Scene scene = new Scene(new FXMLLoader(ATMApplication.class.getResource("ATM.fxml")).load(), 870, 750);
            stage.setTitle("ATM");
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            ATMMain.log("Error loading screen " + e.getMessage());
            System.exit(1);
        }

        DisplayScreen.resetDisplay();
        log("Loaded screen");
    }

    public static void updateStatus(Status status) {
        for (StatusSubscriber statusSubscriber : statusSubscribers) {
            statusSubscriber.statusChanged(status);
        }
    }

    private static void updateStock(int amount) throws InvalidAmountException {
        if(stock < amount) {
            throw new InvalidAmountException("Not enough stock");
        }
        stock -= amount;
    }

    public static void boot(Stage stage){
        ATMMain.stage = stage;
        ATMError.boot(ATMMain.stage,
                (CardReader) statusSubscribers[0],
                (CashDispenser) statusSubscribers[1],
                (ReceiptPrinter) statusSubscribers[2]);

        ATMController.setHardware(
                (CardReader) statusSubscribers[0],
                (CashDispenser) statusSubscribers[1],
                (ReceiptPrinter) statusSubscribers[2],
                (Keypad) statusSubscribers[3]);

        setupLogger();

        try{
            Authenticator.initialize();
        }
        catch(ConnectionError e){
            ATMError.fatalError();
            return;
        }

        startScreen();
    }

    public static void startScreen() {
        if(stock < 100){
            ATMError.noMoreStock();
            return;
        }

        DisplayScreen.putTitles("Please enter your card", "");

        loadScreen(Status.INIT);
    }

    public static void askForCode() {
        DisplayScreen.putTitles("Please enter your code :", "* ".repeat(keypad.getCodeSize()));

        loadScreen(Status.CARD_CODE);
    }

    public static void menuScreen() {
        DisplayScreen.putTitles("Welcome to this ATM", "");

        DisplayScreen.addOption("View Balance", ATMMain::showBalance);
        DisplayScreen.addOption("Withdraw Cash", ATMMain::withdraw);

        loadScreen(Status.MAIN_MENU);
    }

    public static void showBalance() {
        DisplayScreen.putTitles("Your current balance:", String.valueOf(ClientInfo.getAccountBalance()));

        DisplayScreen.addOption("Return", ATMMain::menuScreen, 5);

        loadScreen(Status.BALANCE);
    }

    public static void withdraw() {
        DisplayScreen.putTitles("Select Amount", "");

        DisplayScreen.addOption("20", ATMMain::withdraw20);
        DisplayScreen.addOption("100", ATMMain::withdraw100);
        DisplayScreen.addOption("50", ATMMain::withdraw50);
        DisplayScreen.addOption("200", ATMMain::withdraw200);
        DisplayScreen.addOption("Other", ATMMain::withdrawCustom);
        DisplayScreen.addOption("Return", ATMMain::menuScreen);

        loadScreen(Status.WITHDRAW);
    }

    public static void withdraw20() {decreaseStock(20);}
    public static void withdraw50() {decreaseStock(50);}
    public static void withdraw100() {decreaseStock(100);}
    public static void withdraw200() {decreaseStock(200);}
    public static void withdrawAmount(int amount) {decreaseStock(amount);}

    public static void withdrawCustom() {
        DisplayScreen.putTitles("Please enter Amount", keypad.getEnteredAmount());

        loadScreen(Status.WITHDRAW_CHOICE);
    }

    private static void decreaseStock(int amount){
        try{
            updateStock(amount);
            ClientInfo.updateBalance(amount);
        }
        catch(InvalidAmountException e){
            ATMError.invalidAmount(e.getMessage());
            return;
        }
        log("Client took " + amount + " to withdraw");

        DisplayScreen.putTitles("Select bank notes ?", "");

        DisplayScreen.addOption("Yes", null, 2);
        DisplayScreen.addOption("No", ATMMain::putNo, 3);

        loadScreen(Status.ASK_NOTE_CHOICE);
    }

    public static void putNo() {
        switch (status){
            case ASK_NOTE_CHOICE:
                ATMMain.transaction();
                break;
            case ASK_RECEIPT:
                ATMMain.takeCard();
                break;
            default:
        }
    }

    public static void putYes() {
        switch (status){
            case ASK_NOTE_CHOICE:
                break;
            case ASK_RECEIPT:
                ATMMain.takeReceipt();
                break;
            default:
        }
    }

    public static void transaction() {
        DisplayScreen.putTitles("Please take your money", "");

        cashDispenser.giveCash();

        loadScreen(Status.TRANSACTION);
    }

    public static void askReceipt() {
        DisplayScreen.putTitles("Do you want a receipt ?", "");

        DisplayScreen.addOption("Yes", ATMMain::putYes, 2);
        DisplayScreen.addOption("No", ATMMain::putNo, 3);

        loadScreen(Status.ASK_RECEIPT);
    }

    public static void takeReceipt() {
        DisplayScreen.putTitles("Please take your receipt", "");

        receiptPrinter.printReceipt();

        loadScreen(Status.TAKE_RECEIPT);
    }

    public static void takeCard() {
        DisplayScreen.putTitles("Please take back your card:", "");

        loadScreen(Status.TAKE_CARD);
    }
}
