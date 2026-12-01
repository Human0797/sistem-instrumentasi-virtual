package id.ac.unsoed.proyek6;

public class GelombangKotak extends BentukGelombang {

    public GelombangKotak(double amplitudo, double frekuensi) {
        super(amplitudo, frekuensi);
    }

    @Override
    public double getNilai(double waktu) {
        double nilaiSinus = Math.sin(2 * Math.PI * getFrekuensi() * waktu);

        if (nilaiSinus >= 0) {
            return getAmplitudo();
        } else {
            return -getAmplitudo();
        }
    }

    @Override
    public double hitungRMS() {
        return getAmplitudo();
    }

    @Override
    public String getNama() {
        return "Kotak";
    }
}
