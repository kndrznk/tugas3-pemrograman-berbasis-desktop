public class Diskon extends MenuItem {
    private double diskon; // dalam bentuk desimal (contoh: 0.1 untuk 10%)

    public Diskon(String nama, String kategori, double diskon) {
        super(nama, 0, kategori); // Diskon tidak memiliki harga beli
        this.diskon = diskon;
    }

    public double getDiskon() {
        return diskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Diskon] " + getNama() + " | Diskon: " + (diskon * 100) + "%");
    }

    @Override
    public String toFileString() {
        return "Diskon;" + getNama() + ";0;" + getKategori() + ";" + diskon;
    }
}