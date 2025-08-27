package braizom.atm_uml.util;

import braizom.atm_uml.ATMApplication;
import javafx.scene.Cursor;
import javafx.scene.image.Image;

import java.util.Objects;

public abstract class GraphicalToggler {
    protected Image empty;
    protected Image full;
    protected boolean init = true;

    protected GraphicalToggler(String emptyPath, String fullPath) {
        empty = new Image(Objects.requireNonNull(ATMApplication.class.getResourceAsStream(emptyPath)));
        full = new Image(Objects.requireNonNull(ATMApplication.class.getResourceAsStream(fullPath)));
    }

    public Image getImage(){
        if (init) {
            return empty;
        }

        return full;
    }

    public Cursor getCursor(){
        if (init) {
            return Cursor.HAND;
        }
        return Cursor.CLOSED_HAND;
    }

    public void toggle(){
        init = !init;
    }
}
