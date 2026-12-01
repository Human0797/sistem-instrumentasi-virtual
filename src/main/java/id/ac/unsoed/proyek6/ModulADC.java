package id.ac.unsoed.proyek6;

/*
 * Modul ADC mengubah sinyal kontinu menjadi sejumlah sampel digital.
 * Model ini dibuat sederhana untuk simulasi pembelajaran.
 */
public class ModulADC {
    private int jumlahSampel;

    public ModulADC(int jumlahSampel) {
        if (jumlahSampel < 2) {
            throw new IllegalArgumentException("Jumlah sampel minimal 2.");
        }
        this.jumlahSampel = jumlahSampel;
    }

    public double[] ambilSampel(BentukGelombang sumber, double durasi) {
        double[] data = new double[jumlahSampel];
        double jarakWaktu = durasi / jumlahSampel;

        for (int i = 0; i < jumlahSampel; i++) {
            double waktu = i * jarakWaktu;
            data[i] = sumber.getNilai(waktu);
        }

        return data;
    }
}
