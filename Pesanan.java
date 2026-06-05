import java.io.*;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
        System.out.println(item.getNama() + " berhasil ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double subtotal = 0;
        double totalDiskon = 0;

        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getDiskon();
            } else {
                subtotal += item.getHarga();
            }
        }
        return subtotal - (subtotal * totalDiskon);
    }

    public void cetakStruk(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            String header = "\n=== STRUK PESANAN ===";
            System.out.println(header);
            bw.write(header);
            bw.newLine();

            double subtotal = 0;
            for (MenuItem item : daftarPesanan) {
                String baris = item.getNama() + " \t- Rp" + item.getHarga();
                if (item instanceof Diskon) {
                    baris = item.getNama() + " \t- Diskon: " + (((Diskon) item).getDiskon() * 100) + "%";
                } else {
                    subtotal += item.getHarga();
                }
                System.out.println(baris);
                bw.write(baris);
                bw.newLine();
            }

            double totalAkhir = hitungTotal();
            String pemisah = "---------------------";
            String strSubtotal = "Subtotal: Rp" + subtotal;
            String strTotal = "Total Bayar: Rp" + totalAkhir;

            System.out.println(pemisah);
            bw.write(pemisah);
            bw.newLine();
            System.out.println(strSubtotal);
            bw.write(strSubtotal);
            bw.newLine();
            System.out.println(strTotal);
            bw.write(strTotal);
            bw.newLine();

            System.out.println("Struk berhasil dicetak dan disimpan ke " + filename);
        } catch (IOException e) {
            System.out.println("Gagal mencetak struk: " + e.getMessage());
        }
    }
}