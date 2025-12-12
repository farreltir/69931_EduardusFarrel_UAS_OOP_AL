package 69931_EduardusFarrel_UAS_OOP_AL;

import java.io.*;
import java.util.*;

public class ItemManager {
    public ArrayList<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        items.add(item);
    }

    public void editItem(String id, String newName, double newPrice, int newStock) {
        for (Item i : items) {
            if (i.getId().equals(id)) {
                i.name = newName;
                i.price = newPrice;
                i.stock = newStock;
                return;
            }
        }
        System.out.println("Item tidak ditemukan!");
    }

    public void deleteItem(String id) {
        items.removeIf(i -> i.getId().equals(id));
    }

    public void searchByName(String name) {
        items.stream()
             .filter(i -> i.getName().toLowerCase().contains(name.toLowerCase()))
             .forEach(Item::printDetail);
    }

    public void searchByCategory(String cat) {
        items.stream()
             .filter(i -> i.getCategory().equalsIgnoreCase(cat))
             .forEach(Item::printDetail);
    }

    public void saveToFile() throws IOException {
        FileWriter fw = new FileWriter("Items.txt");
        for (Item i : items) fw.write(i.toFileString() + "\n");
        fw.close();
    }
}
