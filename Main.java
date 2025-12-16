public class Main {
    public static void main(String[] args) {
        Perpustakaan perpustakaan = new Perpustakaan();

        Item buku = new Buku("Laskar Pelangi", "B001", true,
                "Andrea Hirata", 529);
        Item majalah = new Majalah("National Geographic", "M001", false,
                120, "Januari");
        Item dvd = new DVD("Interstellar", "D001", true,
                169, "Sci-Fi");

        perpustakaan.tambahItem(buku);
        perpustakaan.tambahItem(majalah);
        perpustakaan.tambahItem(dvd);

        perpustakaan.tampilkanSemuaItem();
    }
}