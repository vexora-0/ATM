public class TransactionCompleteState extends ATMState {

    public TransactionCompleteState(ATM atm) {
        super(atm);
        System.out.println("Would you like another transaction? (Press eject to finish)");
    }

    @Override
    public void selectTransaction(TransactionType type) {
        atm.setState(atm.getMenuState());
        atm.getCurrentState().selectTransaction(type);
    }

    @Override
    public void ejectCard() {
        System.out.println("Please take your card. Thank you for using our ATM!");
        atm.setCurrentCard(null);
        atm.setState(atm.getReadyState());
    }
}
