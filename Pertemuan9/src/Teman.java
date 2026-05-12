/* NIM  : 24060124140200
   Nama : Muhammad Zaidaan Ardiyansyah
   Tanggal  : 8 Mei 2026
*/

import java.util.*;

public class Teman {

    private int nbelm;
    private List<String> Lnama;

    public Teman() {
        this.Lnama = new ArrayList<>();
        this.nbelm = 0;
    }

    public int getNbelm() {
        return this.nbelm;
    }

    public String getNama(int indeks) {
        return this.Lnama.get(indeks);
    }

    public void setNama(String nama, int indeks) {
        this.Lnama.set(indeks, nama);
    }

    public void addNama(String nama) {
        this.Lnama.add(nama);
        this.nbelm++;
    }

    public void delNama(String nama) {
        this.Lnama.remove(nama);
        this.nbelm--;
    }

    public boolean isMember(String nama) {
        for (String n : Lnama) {
            if (n == nama) {
                return true;
            }
        }
        return false;
    }

    public void gantiNama(String nama, String namaBaru) {
        this.Lnama.set(this.Lnama.indexOf(nama), namaBaru);
    }

    public int countNama(String nama) {
        int count = 0;
        for (String n : Lnama) {
            if (n == nama) {
                count++;
            }
        }
        return count;
    }

    public void showTeman() {
        for (String n : Lnama) {
            System.out.println("-" + n);
        }
    }

}
