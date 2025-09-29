public class ATM {
    private ATMState currentState;
    private ReadyState readyState;
    private CardInsertedState cardInsertedState;
    private PinEntryState pinEntryState;
    private MenuState menuState;
    private WithdrawalState withdrawalState;
    private TransactionCompleteState transactionCompleteState;

    private Card currentCard;
    private double cashAvailable;

    public ATM() {
        this.cashAvailable = 10000.0;

        readyState = new ReadyState(this);
        cardInsertedState = new CardInsertedState(this);
        pinEntryState = new PinEntryState(this);
        menuState = new MenuState(this);
        withdrawalState = new WithdrawalState(this);
        transactionCompleteState = new TransactionCompleteState(this);

        currentState = readyState;
        System.out.println("ATM is ready. Please insert your card.");
    }

    public void setState(ATMState state) {
        this.currentState = state;
    }

    public void insertCard(Card card) {
        currentState.insertCard(card);
    }

    public void enterPin(int pin) {
        currentState.enterPin(pin);
    }

    public void selectTransaction(TransactionType type) {
        currentState.selectTransaction(type);
    }

    public void enterAmount(double amount) {
        currentState.enterAmount(amount);
    }

    public void completeTransaction() {
        currentState.completeTransaction();
    }

    public void ejectCard() {
        currentState.ejectCard();
    }

    // State getters
    public ReadyState getReadyState() {
        return readyState;
    }

    public CardInsertedState getCardInsertedState() {
        return cardInsertedState;
    }

    public PinEntryState getPinEntryState() {
        return pinEntryState;
    }

    public MenuState getMenuState() {
        return menuState;
    }

    public WithdrawalState getWithdrawalState() {
        return withdrawalState;
    }

    public TransactionCompleteState getTransactionCompleteState() {
        return transactionCompleteState;
    }

    // Card and cash management
    public void setCurrentCard(Card card) {
        this.currentCard = card;
    }

    public Card getCurrentCard() {
        return currentCard;
    }

    public double getCashAvailable() {
        return cashAvailable;
    }

    public void dispenseCash(double amount) {
        cashAvailable -= amount;
    }

    public ATMState getCurrentState() {
        return currentState;
    }
}
