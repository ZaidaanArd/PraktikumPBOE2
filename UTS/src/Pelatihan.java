public class Pelatihan {
    private String kode;
    private String nama;
    private int kuota;
    private String instruktur;
    private double harga;
    private static double pajak = 0.15;

    public Pelatihan(){
        
    }

    public Pelatihan(String kode, String nama, int kuota, String instruktur, double harga, double pajak) {
        this.kode = kode;
        this.nama = nama;
        this.kuota = kuota;
        this.instruktur = instruktur;
        this.harga = harga;
        Pelatihan.pajak = pajak;
    }

    // getter
    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getKuota() {
        return kuota;
    }

    public String getInstruktur() {
        return instruktur;
    }

    public double getHarga() {
        return harga;
    }

    public static double getPajak() {
        return pajak;
    }

    // setter
    public void setPajak(double pajak) {
        Pelatihan.pajak = pajak;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setKuota(int kuota) {
        this.kuota = kuota;
    }

    public void setInstruktur(String instruktur) {
        this.instruktur = instruktur;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    //method
    public void printInfo() {
        System.out.println("kode: "+ getKode());
        System.out.println("nama:"+ getNama());
        System.out.println("kuota: "+ getKuota());
        System.out.println("harga: "+ getHarga());
        System.out.println("pajak: "+ getPajak());
        System.out.println("Harga akhir: "+ hargaAkhir());

    }

    public double hargaAkhir() {
        return getHarga() - (getHarga() * getPajak());
    }


}
