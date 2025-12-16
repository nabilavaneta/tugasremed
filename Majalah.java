public class Majalah extends Item {
    private int edisi;
    private String bulanTerbit;

    public Majalah(String judul, String idItem, boolean tersedia,
                   int edisi, String bulanTerbit) {
        super(judul, idItem, tersedia);
        this.edisi = edisi;
        this.bulanTerbit = bulanTerbit;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Edisi: " + edisi);
        System.out.println("Bulan Terbit: " + bulanTerbit);
        System.out.println("---------------------------");
    }
}