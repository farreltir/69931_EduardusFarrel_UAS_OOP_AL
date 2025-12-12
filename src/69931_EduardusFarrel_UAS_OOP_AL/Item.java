package 69931_EduardusFarrel_UAS_OOP_AL;

public abstract class Item implements Printable {
    protected String id;
    protected String name;
    protected double price;
    protected int stock;

    public Item(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public abstract String getCategory();

    public void reduceStock(int qty) {
        if (qty > stock) throw new IllegalArgumentException("Stock tidak cukup!");
        stock -= qty;
    }

    @Override
    public void printDetail() {
        System.out.println("[" + getCategory() + "] " + name +
                " | Rp" + price + " | Stok: " + stock);
    }

    public String toFileString() {
        return id + ";" + name + ";" + price + ";" + stock + ";" + getCategory();
    }

    // Getter
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
}
