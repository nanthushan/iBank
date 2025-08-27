package braizom.atm_uml.outputs;

import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.util.GraphicalToggler;
import braizom.atm_uml.util.Status;
import braizom.atm_uml.util.StatusSubscriber;

public class CashDispenser extends GraphicalToggler implements StatusSubscriber {
    private Status status;

    public CashDispenser() {
        super("img/CashDispenser.png",
                "img/CashDispenserFull.png");
    }

    public void giveCash() {
        init = false;
    }

    @Override
    public void statusChanged(Status status) {
        this.status = status;
    }

    @Override
    public void toggle() {
        if(status == Status.TRANSACTION){
            init = true;
            ATMMain.askReceipt();
        }
    }
}
