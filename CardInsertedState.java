public class CardInsertedState extends ATMState {

    public CardInsertedState(ATM atm) {
        super(atm);
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("Card validated. Please enter your PIN:");
        atm.setState(atm.getPinEntryState());
    }
}
