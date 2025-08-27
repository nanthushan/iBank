package braizom.atm_uml.util;

import braizom.atm_uml.ATMApplication;
import braizom.atm_uml.exceptions.ConnectionError;
import braizom.atm_uml.exceptions.TooManyAttemptsException;
import braizom.atm_uml.main.ATMMain;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Random;

public class Authenticator {
    private Authenticator() {}
    private static final Random RAND = new Random();

    private static JsonNode bank;
    private static JsonNode bankAccount;
    private static int countAttempts = 0;
    private static final boolean USE_RANDOM = true;

    public static void initialize() throws ConnectionError {
        try {
            bank = new ObjectMapper().readTree(ATMApplication.class.getResource("bank.json"));

        } catch (IOException e) {
            ATMMain.log("Error reading bank");
            throw new ConnectionError(e.getMessage());
        }
    }

    private static void setBankAccount(int cardCode) {
        if(USE_RANDOM){
            bankAccount = bank.get(RAND.nextInt(bank.size()));
        }
        else{
            for (JsonNode node : bank) {
                if(node.get("code").asInt() == cardCode) {
                    bankAccount = node;
                }
            }
        }
    }

    public static boolean authenticate(int cardCode) throws ConnectionError, TooManyAttemptsException {
        setBankAccount(cardCode);

        if(bankAccount == null) {
            throw new ConnectionError("No bank account");
        }

        ATMMain.log("Chosen account: " + bankAccount.get("name").asText());

        if(cardCode == bankAccount.get("code").asInt()) {
            ClientInfo.setClientName(bankAccount.get("name").asText());
            ClientInfo.setCardNumber(bankAccount.get("number").asText());
            ClientInfo.setCardCode(bankAccount.get("code").asInt());
            ClientInfo.setCardType(bankAccount.get("type").asText());
            ClientInfo.setAccountBalance(bankAccount.get("balance").asDouble());

            return true;
        }

        if(countAttempts++ == 2){
            countAttempts = 0;
            throw new TooManyAttemptsException("");
        }

        return false;
    }
}
