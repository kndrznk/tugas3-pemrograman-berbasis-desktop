public class Minuman extends MenuItem {
    private String jenisMinuman; // contoh: Panas, Dingin

    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Minuman] " + getNama() + " | Kategori: " + getKategori() +
                " | Jenis: " + jenisMinuman + " | Harga: Rp" + getHarga());
    }

    @Override
    public String toFileString() {
        return "Minuman;" + getNama() + ";" + getHarga() + ";" + getKategori() + ";" + jenisMinuman;
    }
}