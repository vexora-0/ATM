public class ReadyState extends ATMState {

    public ReadyState(ATM atm) {
        super(atm);
    }

    @Override
    public void insertCard(Card card) {
        System.out.println("Card inserted. Validating...");
        atm.setCurrentCard(card);
        atm.setState(atm.getCardInsertedState());
        atm.getCurrentState().insertCard(card);
    }
}
