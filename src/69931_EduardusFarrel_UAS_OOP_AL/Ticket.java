package 69931_EduardusFarrel_UAS_OOP_AL;

public class Ticket extends Item {
    private String seatType;

    public Ticket(String id, String name, double price, int stock, String seatType) {
        super(id, name, price, stock);
        this.seatType = seatType;
    }

    @Override
    public String getCategory() {
        return "Ticket";
    }

    @Override
    public void printDetail() {
        super.printDetail();
        System.out.println("Seat Type: " + seatType);
    }
}
