package braizom.atm_uml.util;

import java.util.logging.Formatter;
import java.util.logging.LogRecord;

public class ATMFormatter extends Formatter {

    @Override
    public String format(LogRecord logRecord) {
        return logRecord.getInstant().toString() + " " + logRecord.getLevel() + ": " + logRecord.getMessage() + "\n";
    }
}
