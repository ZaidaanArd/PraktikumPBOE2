package Piaraan;
/* NIM  : 24060124140200
   Nama : Muhammad Zaidaan Ardiyansyah
   Tanggal  : 8 Mei 2026
*/

public class Anjing extends Anabul {
    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void gerak() {
        System.out.println("melata");
    }

    @Override
    public void suara() {
        System.out.println("guk-guk");
    }
}
