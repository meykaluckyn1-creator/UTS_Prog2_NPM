import java.util.Scanner;
import java.util.ArrayList;

public class MainClass {

    public static void main(String[] args) {

        try ( // Variabel lokal (hanya digunakan dalam method main)
                Scanner input = new Scanner(System.in)) {
            ArrayList<Barang> listBarang = new ArrayList<>();
            
            int pilih = 0;
            
            while (pilih != 3) {
                
                // Menu sederhana
                System.out.println("===== MENU PROGRAM =====");
                System.out.println("1. Tambah Data Barang");
                System.out.println("2. Tampilkan Semua Data");
                System.out.println("3. Keluar");
                System.out.print("Pilih menu : ");
                pilih = input.nextInt();
                input.nextLine(); // membersihkan buffer
                switch (pilih) {
                    case 1 -> {
                        // Tambah data barang baru
                        
                        // Variabel lokal
                        System.out.print("Masukkan nama barang : ");
                        String nama = input.nextLine();
                        System.out.print("Masukkan jumlah      : ");
                        int jumlah = input.nextInt();
                        System.out.print("Masukkan harga       : ");
                        double harga = input.nextDouble();
                        // Membuat objek barang menggunakan konstruktor berparameter
                        Barang b = new Barang(nama, jumlah, harga);
                        // Menambahkan ke dalam array list
                        listBarang.add(b);
                        System.out.println("Data berhasil ditambahkan!");
                        System.out.println();
                    }
                    case 2 -> {
                        // Menampilkan semua data barang
                        if (listBarang.isEmpty()) {
                            System.out.println("Belum ada data barang.");
                        } else {
                            System.out.println("===== DATA BARANG =====");
                            for (Barang b : listBarang) {
                                b.tampilkanData();
                            }
                        }
                    }
                    case 3 -> System.out.println("Keluar dari program...");
                    default -> System.out.println("Menu tidak tersedia.");
                }
                
                System.out.println();
            }
        }
    }
}
