import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

// Main class with console menu.
 public class Main {
    private static BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("=== Simple Bank Management System ===");
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: createAccountFlow(); break;
                case 2: viewAccountFlow(); break;
                case 3: depositFlow(); break;
                case 4: withdrawFlow(); break;
                case 5: transferFlow(); break;
                case 6: transactionHistoryFlow(); break;
                case 7: listAccountsFlow(); break;
                case 8: deleteAccountFlow(); break;
                case 9: System.out.println("Goodbye!"); System.exit(0); break;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Create new account");
        System.out.println("2. View account details (PIN required)");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw (PIN required)");
        System.out.println("5. Transfer (PIN required)");
        System.out.println("6. Show transaction history (PIN required)");
        System.out.println("7. List all accounts (summary)");
        System.out.println("8. Delete account (PIN required)");
        System.out.println("9. Exit");
    }

    private static void createAccountFlow() {
        try {
            System.out.print("Enter name: ");
            String name = reader.readLine().trim();
            int pin;
            while (true) {
                pin = readInt("Set a 4-digit PIN: ");
                if (pin >= 1000 && pin <= 9999) break;
                System.out.println("PIN must be 4 digits.");
            }
            double init = readDouble("Initial deposit (>=0): ");
            if (init < 0) { System.out.println("Initial deposit cannot be negative."); return; }
            Account a = bank.createAccount(name, pin, init);
            System.out.println("Account created! Account number: " + a.accountNumber);
        } catch (Exception e) {
            System.out.println("Error creating account: " + e.getMessage());
        }
    }

    private static void viewAccountFlow() {
        long accNo = readLong("Enter account number: ");
        int pin = readInt("Enter PIN: ");
        if (!bank.verifyPin(accNo, pin)) { System.out.println("Invalid account or PIN."); return; }
        Account a = bank.findAccount(accNo);
        if (a == null) { System.out.println("Account not found."); return; }
        System.out.println("Account Number: " + a.accountNumber);
        System.out.println("Name: " + a.name);
        System.out.println("Balance: " + String.format("%.2f", a.balance));
        System.out.println("Created At: " + a.createdAt);
    }

    private static void depositFlow() {
        long accNo = readLong("Enter account number: ");
        double amt = readDouble("Enter amount to deposit: ");
        if (amt <= 0) { System.out.println("Amount must be > 0."); return; }
        boolean ok = bank.deposit(accNo, amt);
        if (ok) System.out.println("Deposit successful.");
        else System.out.println("Deposit failed (account not found).");
    }

    private static void withdrawFlow() {
        long accNo = readLong("Enter account number: ");
        int pin = readInt("Enter PIN: ");
        if (!bank.verifyPin(accNo, pin)) { System.out.println("Invalid account or PIN."); return; }
        double amt = readDouble("Enter amount to withdraw: ");
        if (amt <= 0) { System.out.println("Amount must be > 0."); return; }
        boolean ok = bank.withdraw(accNo, amt);
        if (ok) System.out.println("Withdraw successful.");
        else System.out.println("Withdraw failed (insufficient funds or account not found).");
    }

    private static void transferFlow() {
        long from = readLong("Enter your account number (from): ");
        int pin = readInt("Enter PIN: ");
        if (!bank.verifyPin(from, pin)) { System.out.println("Invalid account or PIN."); return; }
        long to = readLong("Enter destination account number (to): ");
        double amt = readDouble("Enter amount to transfer: ");
        if (amt <= 0) { System.out.println("Amount must be > 0."); return; }
        boolean ok = bank.transfer(from, to, amt);
        if (ok) System.out.println("Transfer successful.");
        else System.out.println("Transfer failed (insufficient funds or account not found).");
    }

    private static void transactionHistoryFlow() {
        long accNo = readLong("Enter account number: ");
        int pin = readInt("Enter PIN: ");
        if (!bank.verifyPin(accNo, pin)) { System.out.println("Invalid account or PIN."); return; }
        List<String> list = bank.getTransactionHistory(accNo);
        if (list.isEmpty()) System.out.println("No transactions found.");
        else {
            System.out.println("Transactions:");
            for (String s : list) System.out.println(s);
        }
    }

    private static void listAccountsFlow() {
        List<String> list = bank.listAccounts();
        if (list.isEmpty()) System.out.println("No accounts.");
        else {
            System.out.println("Accounts summary:");
            for (String s : list) System.out.println(s);
        }
    }

    private static void deleteAccountFlow() {
        long accNo = readLong("Enter account number to delete: ");
        int pin = readInt("Enter PIN: ");
        if (!bank.verifyPin(accNo, pin)) { System.out.println("Invalid account or PIN."); return; }
        System.out.print("Type YES to confirm deletion: ");
        try {
            String confirm = reader.readLine().trim();
            if (!"YES".equals(confirm)) { System.out.println("Deletion cancelled."); return; }
            boolean ok = bank.deleteAccount(accNo);
            if (ok) System.out.println("Account deleted.");
            else System.out.println("Delete failed.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // -------- helper input methods with validation -------
    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = reader.readLine();
                return Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = reader.readLine();
                return Long.parseLong(line.trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = reader.readLine();
                return Double.parseDouble(line.trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid amount (number).");
            }
        }
    }
}
