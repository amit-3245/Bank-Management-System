import java.text.SimpleDateFormat;
import java.util.Date;


 // Account class to holds , accountNumber, name, balance, pin, createdAt
 public class Account {
    public long accountNumber;
    public String name;
    public double balance;
    public int pin; // 4-digit PIN
    public String createdAt;

    // Constructor
    public Account(long accountNumber, String name, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.pin = pin;
        this.createdAt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    // Create Account object from CSV line 
    public static Account fromCSV(String line) {
        
        // Format: accountNumber,name,balance, pin,createdAt
        String[] parts = line.split("\\|", -1);
        long accNo = Long.parseLong(parts[0]);
        String name = parts[1];
        double bal = Double.parseDouble(parts[2]);
        int pin = Integer.parseInt(parts[3]);
        Account a = new Account(accNo, name, bal, pin);
        if (parts.length > 4) a.createdAt = parts[4];
        return a;
    }
// Convert account to CSV line
    public String toCSV() {
        return accountNumber + "|" + name + "|" + balance + "|" + pin + "|" + createdAt;
    }
public String summary() {
        return accountNumber + " | " + name + " | Balance: " + String.format("%.2f", balance);
    }
}
