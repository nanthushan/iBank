package braizom.atm_uml.outputs;

import braizom.atm_uml.controllers.ErrorController;
import braizom.atm_uml.util.Tuple;

public class DisplayErrorScreen {
    private DisplayErrorScreen() {}

    private static Tuple<String, Runnable> option;
    private static String title;
    private static String title1;

    public static void setOption(String optionText, Runnable option) throws ArrayIndexOutOfBoundsException {
        DisplayErrorScreen.option = new Tuple<>(optionText, option);
    }

    public static void putTitles(String title, String title1) {
        DisplayErrorScreen.title = title;
        DisplayErrorScreen.title1 = title1;
    }

    public static void resetDisplay() {
        option = null;
        title = "";
        title1 = "";
    }

    public static void loadDisplay() {
        ErrorController.setScreenContents(title, title1);
        ErrorController.setScreenOption(option);
    }
}
