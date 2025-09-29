public abstract class ATMState {
    protected ATM atm;

    public ATMState(ATM atm) {
        this.atm = atm;
    }

    public void insertCard(Card card) {
        System.out.println("Invalid operation for current state");
    }

    public void enterPin(int pin) {
        System.out.println("Invalid operation for current state");
    }

    public void selectTransaction(TransactionType type) {
        System.out.println("Invalid operation for current state");
    }

    public void enterAmount(double amount) {
        System.out.println("Invalid operation for current state");
    }

    public void completeTransaction() {
        System.out.println("Invalid operation for current state");
    }

    public void ejectCard() {
        System.out.println("Invalid operation for current state");
    }
}
