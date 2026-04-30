package no4;

/* NIM  : 24060124140200
   Nama : Muhammad Zaidaan Ardiyansyah
   Tanggal  : 30 April 2026
*/

public class Mahasiswa extends CivitasAkademika {
    private String nim;
    private Dosen dosenWali;

    public Mahasiswa(String nama, String nim) {
        super(nama);
        this.nim = nim;
    }

    public void setNIM(String nim) {
        this.nim = nim;
    }

    @Override
    public String getNomor() {
        return this.nim;
    }

    public Dosen getDosenWali() {
        return this.dosenWali;
    }

    public void setWali(Dosen dosenWali) {
        this.dosenWali = dosenWali;
    }

    public void tampilDataMahasiswa() {
        System.out.println("NIM: " + getNomor());
        System.out.println("Nama Mahasiswa: " + this.getNama());
        System.out.println("Dosen Wali: " + this.dosenWali.getNama());
    }
}
