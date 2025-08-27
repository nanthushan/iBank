package braizom.atm_uml.outputs;

import braizom.atm_uml.controllers.ATMController;
import braizom.atm_uml.util.Tuple;

import java.util.ArrayList;

public class DisplayScreen {
    private DisplayScreen() {}

    private static final ArrayList<Tuple<String, Runnable>> options = new ArrayList<>(6);
    private static String title;
    private static String title1;

    public static void addOption(String optionText, Runnable option) throws ArrayIndexOutOfBoundsException {
        if(options.size() == 6) {
            throw new ArrayIndexOutOfBoundsException("Not allowed to add option - Screen contents already full");
        }
        options.add(new Tuple<>(optionText, option));
    }

    public static void addOption(String optionText, Runnable option, int i) throws ArrayIndexOutOfBoundsException {
        if(options.size() == 6 || i >= 6) {
            throw new ArrayIndexOutOfBoundsException("Not allowed to add option");
        }

        if(options.size() < i) {
            for(int j = options.size(); j < i; j++) {
                options.add(null);
            }
        }

        options.add(new Tuple<>(optionText, option));
    }

    public static void putTitles(String title, String title1) {
        DisplayScreen.title = title;
        DisplayScreen.title1 = title1;
    }

    public static void resetDisplay() {
        options.clear();
        title = "";
        title1 = "";
    }

    public static void loadDisplay() {
        ATMController.setScreenContents(title, title1);
        ATMController.setScreenOptions(options.toArray(new Tuple[6]));
    }
}
