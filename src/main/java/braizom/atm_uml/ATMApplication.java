package braizom.atm_uml;

import braizom.atm_uml.main.ATMMain;
import javafx.application.Application;
import javafx.stage.Stage;

public class ATMApplication extends Application {

    @Override
    public void start(Stage stage) {
        ATMMain.boot(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}