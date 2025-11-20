public class Barang {

    // Variabel global (atribut)
    private String nama;
    private int jumlah;
    private double harga;

    // Konstruktor default (tanpa parameter)
    public Barang() {
        nama = "";
        jumlah = 0;
        harga = 0.0;
    }

    // Konstruktor berparameter (mengisi nilai awal atribut)
    public Barang(String nama, int jumlah, double harga) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    // Method set dan get untuk tiap atribut
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }

    // Method tambahan untuk menampilkan isi objek
    public void tampilkanData() {
        System.out.println("Nama Barang : " + nama);
        System.out.println("Jumlah      : " + jumlah);
        System.out.println("Harga       : " + harga);
        System.out.println("---------------------------");
    }
}
