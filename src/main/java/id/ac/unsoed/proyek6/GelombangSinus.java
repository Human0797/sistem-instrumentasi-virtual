package id.ac.unsoed.proyek6;

public class GelombangSinus extends BentukGelombang {

    public GelombangSinus(double amplitudo, double frekuensi) {
        super(amplitudo, frekuensi);
    }

    @Override
    public double getNilai(double waktu) {
        return getAmplitudo() * Math.sin(2 * Math.PI * getFrekuensi() * waktu);
    }

    @Override
    public double hitungRMS() {
        return getAmplitudo() / Math.sqrt(2);
    }

    @Override
    public String getNama() {
        return "Sinus";
    }
}
