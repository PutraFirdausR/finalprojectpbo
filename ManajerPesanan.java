import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ManajerPesanan implements OperasiPenyewaan {
    private ArrayList<Pesanan> daftarPesanan = new ArrayList<>();

    @Override
    public void tambahPesanan(Pesanan p) {
        daftarPesanan.add(p);
        System.out.println("\n[!] Pesanan atas nama " + p.formatUntukFile().split(",")[0] + " berhasil dicatat.");
    }

    @Override
    public void tampilkanRiwayat() {
        if (daftarPesanan.isEmpty()) {
            System.out.println("\n[!] Belum ada riwayat pesanan.");
        } else {
            System.out.println("\n=== RIWAYAT PESANAN ===");
            for (Pesanan p : daftarPesanan) {
                p.cetakStruk();
            }
        }
    }

    @Override
    public void simpanKeFile() {
        try {
            File file = new File("DataBookingFutsal.txt");
            FileWriter writer = new FileWriter(file, true);
            for (Pesanan p : daftarPesanan) {
                writer.write(p.formatUntukFile() + "\n");
            }
            writer.close();
            System.out.println("\n[!] Data berhasil disimpan ke DataBookingFutsal.txt");
        } catch (IOException e) {
            System.out.println("\n[X] Terjadi kesalahan saat menyimpan file.");
        }
    }
}