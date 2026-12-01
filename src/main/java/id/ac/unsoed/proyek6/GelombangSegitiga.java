package id.ac.unsoed.proyek6;

public class GelombangSegitiga extends BentukGelombang {

    public GelombangSegitiga(double amplitudo, double frekuensi) {
        super(amplitudo, frekuensi);
    }

    @Override
    public double getNilai(double waktu) {
        double posisi = (getFrekuensi() * waktu) % 1;
        double nilai = 1 - 4 * Math.abs(posisi - 0.5);
        return getAmplitudo() * nilai;
    }

    @Override
    public double hitungRMS() {
        return getAmplitudo() / Math.sqrt(3);
    }

    @Override
    public String getNama() {
        return "Segitiga";
    }
}
