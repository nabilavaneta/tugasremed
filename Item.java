public class Item {
    
    private String judul;
    private String idItem;
    private boolean tersedia;

    
    public Item(String judul, String idItem, boolean tersedia) {
        this.judul = judul;
        this.idItem = idItem;
        this.tersedia = tersedia;
    }

    
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getIdItem() {
        return idItem;
    }

    public void setIdItem(String idItem) {
        this.idItem = idItem;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    
    public void tampilInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("ID Item: " + idItem);
        System.out.println("Status: " + (tersedia ? "Tersedia" : "Dipinjam"));
    }
}