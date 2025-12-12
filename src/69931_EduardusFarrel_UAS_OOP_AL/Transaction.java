package 69931_EduardusFarrel_UAS_OOP_AL;

import java.time.LocalDateTime;

public class Transaction {
    public String itemName;
    public int qty;
    public double total;
    public LocalDateTime time;

    public Transaction(String itemName, int qty, double total) {
        this.itemName = itemName;
        this.qty = qty;
        this.total = total;
        this.time = LocalDateTime.now();
    }

    public String toFileString() {
        return time + ";" + itemName + ";" + qty + ";" + total;
    }
}
