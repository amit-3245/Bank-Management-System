import java.text.SimpleDateFormat;
import java.util.Date;


 //class to keep Transaction records, timestamp, accountNumber, type, amount, balanceAfter, note
public class Transaction {
    public String timestamp;
    public long accountNumber;
    public String type; 
    public double amount;
    public double balanceAfter;
    public String note; 

    public Transaction(long accountNumber, String type, double amount, double balanceAfter, String note) {
        this.timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.note = note == null ? "" : note;
    }

    public static Transaction fromCSV(String line) {
        String[] p = line.split("\\|", -1);
        Transaction t = new Transaction(Long.parseLong(p[1]), p[2], Double.parseDouble(p[3]), Double.parseDouble(p[4]), p[5]);
        t.timestamp = p[0];
        return t;
    }

    public String toCSV() {
        return timestamp + "|" + accountNumber + "|" + type + "|" + amount + "|" + balanceAfter + "|" + note;
    }

    public String display() {
        return timestamp + " | " + type + " | " + amount + " | BalAfter: " + String.format("%.2f", balanceAfter) + (note.isEmpty() ? "" : " | " + note);
    }
}
