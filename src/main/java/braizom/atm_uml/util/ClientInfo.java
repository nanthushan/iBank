package braizom.atm_uml.util;

import braizom.atm_uml.exceptions.InvalidAmountException;

public class ClientInfo {
    private ClientInfo(){}

    private static String clientName;
    private static String cardNumber;
    private static String cardType;
    private static int cardCode;
    private static double accountBalance;

    public static String getCardNumber() {
        return cardNumber;
    }
    public static String getCardType() {
        return cardType;
    }
    public static int getCardCode() {
        return cardCode;
    }
    public static String getClientName() {
        return clientName;
    }
    public static double getAccountBalance() {
        return accountBalance;
    }

    public static void setCardNumber(String cardNumber) {
        ClientInfo.cardNumber = cardNumber;
    }
    public static void setCardType(String cardType) {
        ClientInfo.cardType = cardType;
    }
    public static void setCardCode(int cardCode) {
        ClientInfo.cardCode = cardCode;
    }
    public static void setClientName(String clientName) {
        ClientInfo.clientName = clientName;
    }
    public static void setAccountBalance(double accountBalance) {
        ClientInfo.accountBalance = accountBalance;
    }

    public static void resetClientInfo(){
        clientName = "";
        cardNumber = "";
        cardType = "";
        cardCode = 0;
        accountBalance = 0.0;
    }

    public static void updateBalance(int amount) throws InvalidAmountException {
        if(accountBalance < amount){
            throw new InvalidAmountException("Account Balance too low");
        }
        accountBalance -= amount;
    }
}
