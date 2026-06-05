public abstract class MenuItem {
    // Encapsulation: menggunakan access modifier private
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter dan Setter
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    
    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    // Metode abstrak untuk diimplementasikan oleh subclass (Polymorphism)
    public abstract void tampilMenu();
    
    // Metode untuk format penyimpanan file teks
    public abstract String toFileString();
}