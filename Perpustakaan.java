import java.util.ArrayList;

public class Perpustakaan {
    private ArrayList<Item> daftarItem = new ArrayList<>();

    public void tambahItem(Item item) {
        daftarItem.add(item);
    }

    // Polymorphism terjadi di sini
    public void tampilkanSemuaItem() {
        for (Item item : daftarItem) {
            item.tampilInfo(); 
            // JVM menentukan method tampilInfo() milik child
        }
    }
}