import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        Pesanan pesananPelanggan = new Pesanan();
        String fileMenu = "menu.txt";
        String fileStruk = "struk.txt";

        // Memuat menu dari file saat program berjalan
        menuRestoran.muatMenuDariFile(fileMenu);

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu Baru");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Terima Pesanan");
            System.out.println("4. Cetak Struk dan Total");
            System.out.println("5. Keluar Program");
            System.out.print("Pilih aksi (1-5): ");

            int pilihan = 0;
            try {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Konsumsi newline

                switch (pilihan) {
                    case 1:
                        System.out.print("Jenis (1: Makanan, 2: Minuman, 3: Diskon): ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Nama: ");
                        String nama = scanner.nextLine();
                        System.out.print("Kategori (misal: Utama/Dessert/Promo): ");
                        String kategori = scanner.nextLine();

                        if (jenis == 1) {
                            System.out.print("Harga: ");
                            double harga = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Jenis Makanan (misal: Berat/Ringan): ");
                            String jenisMakanan = scanner.nextLine();
                            menuRestoran.tambahMenu(new Makanan(nama, harga, kategori, jenisMakanan));
                        } else if (jenis == 2) {
                            System.out.print("Harga: ");
                            double harga = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Jenis Minuman (misal: Panas/Dingin): ");
                            String jenisMinuman = scanner.nextLine();
                            menuRestoran.tambahMenu(new Minuman(nama, harga, kategori, jenisMinuman));
                        } else if (jenis == 3) {
                            System.out.print("Besar Diskon (contoh: 0,1 untuk 10%): ");
                            // Gunakan tanda koma atau titik tergantung locale komputer
                            double diskon = scanner.nextDouble();
                            scanner.nextLine();
                            menuRestoran.tambahMenu(new Diskon(nama, kategori, diskon));
                        }
                        menuRestoran.simpanMenuKeFile(fileMenu); // Otomatis simpan
                        break;
                    case 2:
                        menuRestoran.tampilkanMenu();
                        break;
                    case 3:
                        menuRestoran.tampilkanMenu();
                        System.out.print("Masukkan nomor menu yang dipesan: ");
                        int nomorPesanan = scanner.nextInt();
                        // Menggunakan custom exception
                        MenuItem item = menuRestoran.getMenuByIndex(nomorPesanan - 1);
                        pesananPelanggan.tambahPesanan(item);
                        break;
                    case 4:
                        pesananPelanggan.cetakStruk(fileStruk);
                        pesananPelanggan = new Pesanan(); // Reset pesanan setelah cetak
                        break;
                    case 5:
                        System.out.println("Menyimpan data...");
                        menuRestoran.simpanMenuKeFile(fileMenu);
                        System.out.println("Terima kasih telah menggunakan program!");
                        berjalan = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Masukan harus berupa angka!");
                scanner.nextLine(); // Bersihkan buffer
            } catch (ItemTidakDitemukanException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan yang tidak terduga: " + e.getMessage());
            }
        }
        scanner.close();
    }
}