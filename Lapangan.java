public class Lapangan {
    private String kodeLapangan;
    private int hargaPerJam;

    public Lapangan(String kodeLapangan, int hargaPerJam) {
        this.kodeLapangan = kodeLapangan;
        this.hargaPerJam = hargaPerJam;
    }

    public String getKodeLapangan() { return kodeLapangan; }
    public int getHargaPerJam() { return hargaPerJam; }

    public void tampilDetail() {
        System.out.println("Lapangan: " + kodeLapangan + " | Harga: Rp" + hargaPerJam + "/jam");
    }
}