public class MTeman {
    public static void main(String[] args) {
        Teman t = new Teman();

        t.addNama("Andi");
        t.addNama("Sari");
        t.addNama("Rina");
        t.addNama("Andi");

        System.out.println("=== Daftar Teman ===");
        t.showTeman();

        System.out.println("Jumlah teman: " + t.getNbelm());
        System.out.println("Nama indeks 1: " + t.getNama(1));
        System.out.println("Apakah 'Budi' ada? " + t.isMember("Andi"));
        System.out.println("Jumlah 'Budi': " + t.countNama("Andi"));

        t.setNama("Yoga", 0);
        t.gantiNama("Rina", "Maya");

        System.out.println("\n=== Setelah ubah ===");
        t.showTeman();

        t.delNama("Andi");
        System.out.println("\n=== Setelah hapus 'Budi' ===");
        t.showTeman();
    }
}