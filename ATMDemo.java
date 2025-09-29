// public class ATMDemo {
//     public static void main(String[] args) {
//         Account account = new Account("123456789", 1000.0);
//         Card card = new Card("4532-1234-5678-9012", 1234, account);

//         ATM atm = new ATM();

//         System.out.println("=== ATM Demo ===\n");

//         atm.insertCard(card);

//         atm.enterPin(1234);

//         atm.selectTransaction(TransactionType.BALANCE_INQUIRY);

//         atm.ejectCard();

//         System.out.println("\n=== Second Transaction ===\n");

//         atm.insertCard(card);
//         atm.enterPin(1234);
//         atm.selectTransaction(TransactionType.WITHDRAWAL);
//         atm.enterAmount(200.0);
//         atm.ejectCard();

//         System.out.println("\n=== Invalid PIN Demo ===\n");
//         atm.insertCard(card);
//         atm.enterPin(9999);
//     }
// }
