package 69931_EduardusFarrel_UAS_OOP_AL;

public class Merchandise extends Item {
    private String size;

    public Merchandise(String id, String name, double price, int stock, String size) {
        super(id, name, price, stock);
        this.size = size;
    }

    @Override
    public String getCategory() {
        return "Merchandise";
    }

    @Override
    public void printDetail() {
        super.printDetail();
        System.out.println("Size: " + size);
    }
}
