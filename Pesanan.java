import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pesanan {
    private String namaPenyewa;
    private Lapangan lapangan;
    private int lamaSewa;
    private LocalDateTime waktuPesan;

    public Pesanan(String namaPenyewa, Lapangan lapangan, int lamaSewa) {
        this.namaPenyewa = namaPenyewa;
        this.lapangan = lapangan;
        this.lamaSewa = lamaSewa;
        this.waktuPesan = LocalDateTime.now();
    }

    public int hitungTotalHarga() {
        return lapangan.getHargaPerJam() * lamaSewa;
    }

    public void cetakStruk() {
        DateTimeFormatter formatWaktu = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("--- STRUK BOOKING ---");
        System.out.println("Waktu      : " + waktuPesan.format(formatWaktu));
        System.out.println("Penyewa    : " + namaPenyewa);
        lapangan.tampilDetail();
        System.out.println("Lama Sewa  : " + lamaSewa + " jam");
        System.out.println("Total Bayar: Rp" + hitungTotalHarga());
        System.out.println("---------------------");
    }

    public String formatUntukFile() {
        return namaPenyewa + "," + lapangan.getKodeLapangan() + "," + lamaSewa + "," + hitungTotalHarga();
    }
}