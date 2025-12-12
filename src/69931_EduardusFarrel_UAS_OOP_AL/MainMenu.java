package 69931_EduardusFarrel_UAS_OOP_AL;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ItemManager im = new ItemManager();
        TransactionManager tm = new TransactionManager();

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Item");
            System.out.println("2. Lihat Semua Item");
            System.out.println("3. Edit Item");
            System.out.println("4. Hapus Item");
            System.out.println("5. Cari Item");
            System.out.println("6. Beli Item");
            System.out.println("7. Simpan Items.txt");
            System.out.println("8. Simpan Report.txt");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            try {
                int c = Integer.parseInt(sc.nextLine());

                switch (c) {
                    case 1 -> {
                        System.out.print("Id: ");
                        String id = sc.nextLine();
                        System.out.print("Nama: ");
                        String name = sc.nextLine();
                        System.out.print("Harga: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Stok: ");
                        int stock = Integer.parseInt(sc.nextLine());
                        System.out.print("Kategori (ticket/merch/record): ");
                        String cat = sc.nextLine();

                        if (cat.equalsIgnoreCase("ticket"))
                            im.addItem(new Ticket(id, name, price, stock, "Regular"));
                        else if (cat.equalsIgnoreCase("merch"))
                            im.addItem(new Merchandise(id, name, price, stock, "M"));
                        else
                            im.addItem(new Recording(id, name, price, stock, "Digital"));
                    }
                    case 2 -> im.items.forEach(Item::printDetail);
                    case 3 -> {
                        System.out.print("ID: ");
                        String id = sc.nextLine();
                        im.editItem(id, "NewName", 12345, 99);
                    }
                    case 4 -> {
                        System.out.print("ID: ");
                        String id = sc.nextLine();
                        im.deleteItem(id);
                    }
                    case 5 -> {
                        System.out.print("Nama dicari: ");
                        String name = sc.nextLine();
                        im.searchByName(name);
                    }
                    case 6 -> {
                        System.out.print("ID item: ");
                        String id = sc.nextLine();
                        Item it = im.items.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
                        if (it == null) { System.out.println("Tidak ada"); break; }
                        System.out.print("Qty: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        double tot = tm.buyItem(it, qty);
                        System.out.println("Total: " + tot);
                    }
                    case 7 -> im.saveToFile();
                    case 8 -> tm.saveReport();
                    case 0 -> System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
