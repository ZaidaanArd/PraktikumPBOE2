/* NIM  : 24060124140200
   Nama : Muhammad Zaidaan Ardiyansyah
   Tanggal  : 6 Mei 2026
*/

public class MAnabul {
    public static void main(String[] args) {

        Anabul[] daftarAnabul = {
                new Anjing("Dawg"),
                new Burung("Goonmaster")
        };

        for (Anabul hewan : daftarAnabul) {
            System.out.println(hewan.getNama());
            hewan.suara();
            hewan.gerak();
        }
    }
}