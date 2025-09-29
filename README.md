# ATM System using State Design Pattern

## UML Class Diagram

```
                    ┌─────────────────┐
                    │       ATM       │
                    ├─────────────────┤
                    │ - currentState  │
                    │ - currentCard   │
                    │ - cashAvailable │
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTransaction() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    └─────────┬───────┘
                              │ uses
                              ▼
                    ┌─────────────────┐
                    │   ATMState      │
                    │   (abstract)    │
                    ├─────────────────┤
                    │ + insertCard()  │
                    │ + enterPin()    │
                    │ + selectTransaction() │
                    │ + enterAmount() │
                    │ + ejectCard()   │
                    └─────────────────┘
                              △
                              │ extends
           ┌─────────────────┬──────────┬────────────────┬──────────────────┐
           │                 │          │                │                  │
    ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌──────────────────┐
    │ ReadyState  │ │CardInserted │ │ PinEntry    │ │ MenuState   │ │TransactionComplete│
    │             │ │   State     │ │   State     │ │             │ │      State        │
    ├─────────────┤ ├─────────────┤ ├─────────────┤ ├─────────────┤ ├──────────────────┤
    │+insertCard()│ │             │ │+enterPin()  │ │+selectTrans │ │ +ejectCard()     │
    └─────────────┘ └─────────────┘ └─────────────┘ │ action()    │ │ +selectTrans     │
                                                    └─────────────┘ │  action()        │
                                                                    └──────────────────┘
                                                    ┌─────────────┐
                                                    │Withdrawal   │
                                                    │   State     │
                                                    ├─────────────┤
                                                    │+enterAmount │
                                                    │()           │
                                                    └─────────────┘

    ┌─────────────┐    ┌─────────────┐    ┌─────────────────┐
    │    Card     │    │   Account   │    │ TransactionType │
    ├─────────────┤    ├─────────────┤    │     (enum)      │
    │ - cardNumber│    │ - accountNo │    ├─────────────────┤
    │ - pin       │    │ - balance   │    │ WITHDRAWAL      │
    │ + validatePin() │ │ + withdraw()│    │ BALANCE_INQUIRY │
    │ + getAccount() │ │ + deposit() │    │ DEPOSIT         │
    └─────────────┘    └─────────────┘    └─────────────────┘
```

## State Pattern Implementation

The State Pattern eliminates complex conditional logic by representing different ATM states as separate classes. Each state handles only the operations valid for that specific state, making the code cleaner and easier to maintain.

**Key States:**
- **ReadyState**: Waits for card insertion
- **CardInsertedState**: Validates card and transitions to PIN entry
- **PinEntryState**: Handles PIN validation
- **MenuState**: Presents transaction options
- **WithdrawalState**: Processes withdrawal requests
- **TransactionCompleteState**: Handles transaction completion and card ejection

The ATM context maintains references to all states and delegates operations to the current state, allowing smooth transitions between different operational modes.
