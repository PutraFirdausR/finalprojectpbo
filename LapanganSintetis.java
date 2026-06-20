public class LapanganSintetis extends Lapangan {
    private String jenisRumput;

    public LapanganSintetis(String kodeLapangan, int hargaPerJam, String jenisRumput) {
        super(kodeLapangan, hargaPerJam);
        this.jenisRumput = jenisRumput;
    }

    @Override
    public void tampilDetail() {
        System.out.println("Lapangan Sintetis (" + jenisRumput + ") : " + getKodeLapangan() + " | Harga: Rp" + getHargaPerJam() + "/jam");
    }
}