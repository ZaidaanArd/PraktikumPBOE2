package Piaraan;
/* NIM  : 24060124140200
   Nama : Muhammad Zaidaan Ardiyansyah
   Tanggal  : 8 Mei 2026
*/

public class Kucing extends Anabul {
    protected double bobot;

    public Kucing(String nama, double bobot) {
        super(nama);
        this.bobot = bobot;
    }

    public double getBobot() {
        return bobot;
    }

    @Override
    public void gerak() {
        System.out.println("melata");
    }

    @Override
    public void suara() {
        System.out.println("meong");
    }

}
