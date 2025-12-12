package 69931_EduardusFarrel_UAS_OOP_AL;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class TransactionManager implements Discountable {
    public ArrayList<Transaction> transactions = new ArrayList<>();

    @Override
    public double applyDiscount(double total) {
        if (total > 3) return total * 0.9;
        return total;
    }

    public double applyFlashSale(double price) {
        var now = java.time.LocalDate.now();
        if (now.getDayOfMonth() == now.getMonthValue()) {
            double discount = (int) (Math.random() * 20) + 10;
            return price * ((100 - discount) / 100.0);
        }
        return price;
    }

    public double buyItem(Item item, int qty) {
        item.reduceStock(qty);
        double total = item.getPrice() * qty;
        total = applyFlashSale(total);
        transactions.add(new Transaction(item.getName(), qty, total));
        return total;
    }

    public void saveReport() throws IOException {
        FileWriter fw = new FileWriter("Report.txt");
        for (Transaction t : transactions) fw.write(t.toFileString() + "\n");
        fw.close();
    }
}
