package id.ac.unsoed.proyek6;

/*
 * Menghitung parameter sinyal dari data sampel (hasil ADC).
 * Semua method menerima array data, lalu mengembalikan satu angka.
 */
public class AnalisisSinyal {

    // Nilai tertinggi
    public double hitungMaksimum(double[] data) {
        double maksimum = data[0];

        for (int i = 1; i < data.length; i++) {
            if (data[i] > maksimum) {
                maksimum = data[i];
            }
        }

        return maksimum;
    }

    // Nilai terendah
    public double hitungMinimum(double[] data) {
        double minimum = data[0];

        for (int i = 1; i < data.length; i++) {
            if (data[i] < minimum) {
                minimum = data[i];
            }
        }

        return minimum;
    }

    // Peak to peak = nilai tertinggi - nilai terendah
    public double hitungPeakToPeak(double[] data) {
        return hitungMaksimum(data) - hitungMinimum(data);
    }

    // Rata-rata (komponen DC)
    public double hitungRataRata(double[] data) {
        double total = 0;

        for (int i = 0; i < data.length; i++) {
            total = total + data[i];
        }

        double rataRata = total / data.length;

        // Angka yang sangat kecil dianggap 0
        if (Math.abs(rataRata) < 0.000000001) {
            rataRata = 0;
        }

        return rataRata;
    }

    // RMS = akar dari rata-rata kuadrat
    public double hitungRMS(double[] data) {
        double total = 0;

        for (int i = 0; i < data.length; i++) {
            total = total + data[i] * data[i];
        }

        return Math.sqrt(total / data.length);
    }

    // Crest factor = nilai puncak / RMS
    public double hitungCrestFactor(double[] data) {
        double rms = hitungRMS(data);

        if (rms == 0) {
            return 0;
        }

        // Nilai puncak diambil dari yang terbesar antara |maksimum| dan |minimum|
        double puncak = Math.max(Math.abs(hitungMaksimum(data)), Math.abs(hitungMinimum(data)));
        return puncak / rms;
    }

    // Menampilkan semua parameter di terminal
    public void tampilkanParameter(double[] data) {
        System.out.println("\nParameter sinyal (hasil sampling):");
        System.out.printf("  Tegangan maksimum : %.3f V%n", hitungMaksimum(data));
        System.out.printf("  Tegangan minimum  : %.3f V%n", hitungMinimum(data));
        System.out.printf("  Peak to peak      : %.3f V%n", hitungPeakToPeak(data));
        System.out.printf("  Rata-rata (DC)    : %.3f V%n", hitungRataRata(data));
        System.out.printf("  RMS               : %.3f V%n", hitungRMS(data));
        System.out.printf("  Crest factor      : %.3f%n", hitungCrestFactor(data));
    }
}
