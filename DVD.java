public class DVD extends Item {
    private int durasi; 
    private String genre;

    public DVD(String judul, String idItem, boolean tersedia,
               int durasi, String genre) {
        super(judul, idItem, tersedia);
        this.durasi = durasi;
        this.genre = genre;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("Genre: " + genre);
        System.out.println("---------------------------");
    }
}