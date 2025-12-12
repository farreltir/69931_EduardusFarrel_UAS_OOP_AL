package 69931_EduardusFarrel_UAS_OOP_AL;

public class Recording extends Item {
    private String format; // digital / CD

    public Recording(String id, String name, double price, int stock, String format) {
        super(id, name, price, stock);
        this.format = format;
    }

    @Override
    public String getCategory() {
        return "Recording";
    }

    @Override
    public void printDetail() {
        super.printDetail();
        System.out.println("Format: " + format);
    }
}
