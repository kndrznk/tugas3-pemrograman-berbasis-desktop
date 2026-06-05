public class Makanan extends MenuItem {
    private String jenisMakanan; // contoh: Pembuka, Utama, Penutup

    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        super(nama, harga, kategori); // Memanggil constructor parent
        this.jenisMakanan = jenisMakanan;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Makanan] " + getNama() + " | Kategori: " + getKategori() +
                " | Jenis: " + jenisMakanan + " | Harga: Rp" + getHarga());
    }

    @Override
    public String toFileString() {
        return "Makanan;" + getNama() + ";" + getHarga() + ";" + getKategori() + ";" + jenisMakanan;
    }
}