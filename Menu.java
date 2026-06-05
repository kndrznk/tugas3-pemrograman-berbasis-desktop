import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
            return;
        }
        for (int i = 0; i < daftarMenu.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarMenu.get(i).tampilMenu(); // Implementasi Polymorphism
        }
    }

    public MenuItem getMenuByIndex(int index) throws ItemTidakDitemukanException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new ItemTidakDitemukanException("Nomor menu " + (index + 1) + " tidak ditemukan!");
        }
        return daftarMenu.get(index);
    }

    // Operasi File: Menyimpan ke .txt
    public void simpanMenuKeFile(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (MenuItem item : daftarMenu) {
                bw.write(item.toFileString());
                bw.newLine();
            }
            System.out.println("Data menu berhasil disimpan ke " + filename);
        } catch (IOException e) {
            System.out.println("Gagal menyimpan menu: " + e.getMessage());
        }
    }

    // Operasi File: Membaca dari .txt
    public void muatMenuDariFile(String filename) {
        daftarMenu.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data[0].equals("Makanan")) {
                    tambahMenu(new Makanan(data[1], Double.parseDouble(data[2]), data[3], data[4]));
                } else if (data[0].equals("Minuman")) {
                    tambahMenu(new Minuman(data[1], Double.parseDouble(data[2]), data[3], data[4]));
                } else if (data[0].equals("Diskon")) {
                    tambahMenu(new Diskon(data[1], data[3], Double.parseDouble(data[4])));
                }
            }
            System.out.println("Data menu berhasil dimuat dari " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("File " + filename + " tidak ditemukan. Memulai dengan menu kosong.");
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }
    }
}