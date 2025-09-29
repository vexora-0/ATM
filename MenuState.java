public class MenuState extends ATMState {

    public MenuState(ATM atm) {
        super(atm);
    }

    @Override
    public void selectTransaction(TransactionType type) {
        Card card = atm.getCurrentCard();
        Account account = card.getAccount();

        switch (type) {
            case WITHDRAWAL:
                System.out.println("Enter amount to withdraw:");
                atm.setState(atm.getWithdrawalState());
                break;
            case BALANCE_INQUIRY:
                System.out.println("Your current balance: $" + account.getBalance());
                atm.setState(atm.getTransactionCompleteState());
                break;
            case DEPOSIT:
                System.out.println("Deposit feature not implemented yet.");
                atm.setState(atm.getTransactionCompleteState());
                break;
        }
    }
}
