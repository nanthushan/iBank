package braizom.atm_uml.outputs;

import braizom.atm_uml.main.ATMMain;
import braizom.atm_uml.util.GraphicalToggler;
import braizom.atm_uml.util.Status;
import braizom.atm_uml.util.StatusSubscriber;

public class ReceiptPrinter extends GraphicalToggler implements StatusSubscriber {
    private Status status;

    public ReceiptPrinter() {
        super("img/ReceiptPrinter.png",
                "img/ReceiptPrinterFull.png");
    }

    public void printReceipt() {
        init = false;
    }

    @Override
    public void statusChanged(Status status) {
        this.status = status;
    }

    @Override
    public void toggle() {
        if(status == Status.TAKE_RECEIPT){
            init = true;
            ATMMain.takeCard();
        }
    }
}
