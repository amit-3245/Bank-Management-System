import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Bank class manages accounts and transactions 
public class Bank {
    private List<Account> accounts;
    private List<Transaction> transactions;
    private long nextAccountNumber;
    private final String accountsFile = "data/accounts.csv";
    private final String transactionsFile = "data/transactions.csv";

    public Bank() {
        accounts = new ArrayList<Account>();
        transactions = new ArrayList<Transaction>();
        nextAccountNumber = 1000000000L; 
    
        loadData();
        
        for (Account a : accounts) {
            if (a.accountNumber >= nextAccountNumber) nextAccountNumber = a.accountNumber + 1;
        }
    }

    // Create a new account 
    public Account createAccount(String name, int pin, double initialDeposit) {
        Account a = new Account(nextAccountNumber++, name, initialDeposit, pin);
        accounts.add(a);
        Transaction t = new Transaction(a.accountNumber, "CREATE", initialDeposit, a.balance, "Account created");
        transactions.add(t);
        appendTransactionToFile(t);
        saveAccounts(); // persist accounts
        return a;
    }

    // Find account by account number
    public Account findAccount(long accNo) {
        for (Account a : accounts) {
            if (a.accountNumber == accNo) return a;
        }
        return null;
    }
    
    public List<String> listAccounts() {
        List<String> out = new ArrayList<String>();
        for (Account a : accounts) out.add(a.summary());
        return out;
    }

    // Deposit
    public boolean deposit(long accNo, double amount) {
        Account a = findAccount(accNo);
        if (a == null) return false;
        a.balance += amount;
        Transaction t = new Transaction(accNo, "DEPOSIT", amount, a.balance, "");
        transactions.add(t);
        appendTransactionToFile(t);
        saveAccounts();
        return true;
    }

    // Withdraw with balance check
    public boolean withdraw(long accNo, double amount) {
        Account a = findAccount(accNo);
        if (a == null) return false;
        if (a.balance < amount) return false;
        a.balance -= amount;
        Transaction t = new Transaction(accNo, "WITHDRAW", amount, a.balance, "");
        transactions.add(t);
        appendTransactionToFile(t);
        saveAccounts();
        return true;
    }

    // Transfer money between accounts
    public boolean transfer(long fromAcc, long toAcc, double amount) {
        Account aFrom = findAccount(fromAcc);
        Account aTo = findAccount(toAcc);
        if (aFrom == null || aTo == null) return false;
        if (aFrom.balance < amount) return false;
        aFrom.balance -= amount;
        aTo.balance += amount;
        Transaction tOut = new Transaction(fromAcc, "TRANSFER_OUT", amount, aFrom.balance, "To:" + toAcc);
        Transaction tIn = new Transaction(toAcc, "TRANSFER_IN", amount, aTo.balance, "From:" + fromAcc);
        transactions.add(tOut);
        transactions.add(tIn);
        appendTransactionToFile(tOut);
        appendTransactionToFile(tIn);
        saveAccounts();
        return true;
    }

    // check transaction history of accounts
    public List<String> getTransactionHistory(long accNo) {
        List<String> out = new ArrayList<String>();
        for (Transaction t : transactions) {
            if (t.accountNumber == accNo) out.add(t.display());
        }
        return out;
    }

    // Delete account 
    public boolean deleteAccount(long accNo) {
        Account a = findAccount(accNo);
        if (a == null) return false;
        accounts.remove(a);
        Transaction t = new Transaction(accNo, "DELETE", 0.0, 0.0, "Account deleted");
        transactions.add(t);
        appendTransactionToFile(t);
        saveAccounts();
        return true;
    }

    // Authenticate PIN
    public boolean verifyPin(long accNo, int pin) {
        Account a = findAccount(accNo);
        if (a == null) return false;
        return a.pin == pin;
    }
// Save accounts list to CSV 
    public void saveAccounts() {
        try {
            File fdir = new File("data");
            if (!fdir.exists()) fdir.mkdir();
            PrintWriter pw = new PrintWriter(new FileWriter(accountsFile, false));
            for (Account a : accounts) {
                pw.println(a.toCSV());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    private void appendTransactionToFile(Transaction t) {
        try {
            File fdir = new File("data");
            if (!fdir.exists()) fdir.mkdir();
            PrintWriter pw = new PrintWriter(new FileWriter(transactionsFile, true));
            pw.println(t.toCSV());
            pw.close();
        } catch (IOException e) {
            System.out.println("Error saving transaction: " + e.getMessage());
        }
    }

    // Load accounts and transactions from files
    private void loadData() {
        try {
            File f = new File(accountsFile);
            if (f.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(f));
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    try {
                        Account a = Account.fromCSV(line);
                        accounts.add(a);
                    } catch (Exception ex) {
                        System.out.println("Skipping bad account line: " + line);
                    }
                }
                br.close();
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }

        // Load transactions
        try {
            File f = new File(transactionsFile);
            if (f.exists()) {
                BufferedReader br = new BufferedReader(new FileReader(f));
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    try {
                        Transaction t = Transaction.fromCSV(line);
                        transactions.add(t);
                    } catch (Exception ex) {
                        System.out.println("Skipping bad transaction line: " + line);
                    }
                }
                br.close();
            }
        } catch (IOException e) {
            System.out.println("Error loading transactions: " + e.getMessage());
        }
    }
}
