public class Buku extends Item {
    private String penulis;
    private int jumlahHalaman;

    public Buku(String judul, String idItem, boolean tersedia,
                String penulis, int jumlahHalaman) {
        super(judul, idItem, tersedia); // akses constructor parent
        this.penulis = penulis;
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("---------------------------");
    }
}