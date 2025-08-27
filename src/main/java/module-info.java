module braizom.atm_uml {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.fasterxml.jackson.databind;
    requires java.smartcardio;
    requires java.logging;

    opens braizom.atm_uml to javafx.fxml;
    exports braizom.atm_uml;
    exports braizom.atm_uml.inputs;
    opens braizom.atm_uml.inputs to javafx.fxml;
    exports braizom.atm_uml.outputs;
    opens braizom.atm_uml.outputs to javafx.fxml;
    exports braizom.atm_uml.util;
    opens braizom.atm_uml.util to javafx.fxml;
    exports braizom.atm_uml.controllers;
    opens braizom.atm_uml.controllers to javafx.fxml;
    exports braizom.atm_uml.main;
    opens braizom.atm_uml.main to javafx.fxml;
    exports braizom.atm_uml.exceptions;
    opens braizom.atm_uml.exceptions to javafx.fxml;
}