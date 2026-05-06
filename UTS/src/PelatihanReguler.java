public class PelatihanReguler extends Pelatihan {
    private int durasi;
    private String level;
    private String metode;

    //konstruktor tanpa parameter
    public PelatihanReguler() {
        super();
    }


    // konstruktor dengan parameter
    public PelatihanReguler(String kode, String nama, int kuota, String instruktur, double harga, double pajak,
            int durasi, String level, String metode) {
        super(kode, nama, kuota, instruktur, harga, pajak);
        this.durasi = durasi;
        this.level = level;
        this.metode = metode;
    }

    // getter
    public int getDurasi() {
        return durasi;
    }

    public String getLevel() {
        return level;
    }

    public String getMetode() {
        return metode;
    }

    // setter
    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void setMetode(String metode) {
        this.metode = metode;
    }

    // method

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("durasi: " + getDurasi());
        System.out.println("level: " + getLevel());
        System.out.println("metode: " + getMetode());
    }

}
