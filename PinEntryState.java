public class PinEntryState extends ATMState {

    public PinEntryState(ATM atm) {
        super(atm);
    }

    @Override
    public void enterPin(int pin) {
        Card card = atm.getCurrentCard();
        if (card != null && card.validatePin(pin)) {
            System.out.println("PIN accepted. Please select a transaction:");
            System.out.println("1. Withdrawal");
            System.out.println("2. Balance Inquiry");
            System.out.println("3. Deposit");
            atm.setState(atm.getMenuState());
        } else {
            System.out.println("Invalid PIN. Card ejected for security.");
            atm.setCurrentCard(null);
            atm.setState(atm.getReadyState());
        }
    }
}
