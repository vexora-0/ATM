public class WithdrawalState extends ATMState {

    public WithdrawalState(ATM atm) {
        super(atm);
    }

    @Override
    public void enterAmount(double amount) {
        Card card = atm.getCurrentCard();
        Account account = card.getAccount();

        if (amount > atm.getCashAvailable()) {
            System.out.println("Insufficient cash in ATM. Please try a smaller amount.");
            return;
        }

        if (account.withdraw(amount)) {
            atm.dispenseCash(amount);
            System.out.println("Transaction successful. $" + amount + " dispensed.");
            System.out.println("Remaining balance: $" + account.getBalance());
            atm.setState(atm.getTransactionCompleteState());
        } else {
            System.out.println("Insufficient funds in your account.");
            atm.setState(atm.getTransactionCompleteState());
        }
    }
}
