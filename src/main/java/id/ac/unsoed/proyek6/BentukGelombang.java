package id.ac.unsoed.proyek6;

public abstract class BentukGelombang {
    private double amplitudo;
    private double frekuensi;

    public BentukGelombang(double amplitudo, double frekuensi) {
        // Konstruktor memakai setter, jadi pengecekan nilai cukup ditulis satu kali.
        setAmplitudo(amplitudo);
        setFrekuensi(frekuensi);
    }

    public double getAmplitudo() {
        return amplitudo;
    }

    public double getFrekuensi() {
        return frekuensi;
    }

    // Setter: nilai boleh diubah, tapi harus lewat pengecekan dulu (enkapsulasi).
    public void setAmplitudo(double amplitudo) {
        if (amplitudo <= 0) {
            throw new IllegalArgumentException("Amplitudo harus lebih dari 0.");
        }
        this.amplitudo = amplitudo;
    }

    public void setFrekuensi(double frekuensi) {
        if (frekuensi <= 0) {
            throw new IllegalArgumentException("Frekuensi harus lebih dari 0.");
        }
        this.frekuensi = frekuensi;
    }

    // Periode = waktu satu gelombang penuh = 1 / frekuensi
    public double getPeriode() {
        return 1.0 / frekuensi;
    }

    // Tegangan puncak ke puncak (peak to peak) = dari -amplitudo sampai +amplitudo
    public double hitungPeakToPeak() {
        return 2 * amplitudo;
    }

    // Menampilkan parameter berdasarkan rumus (teori).
    // hitungRMS() dan getNama() dipilih otomatis sesuai jenis gelombangnya (polimorfisme).
    public void tampilkanParameterTeori() {
        System.out.println("Parameter teori gelombang " + getNama() + ":");
        System.out.printf("  Frekuensi       : %.2f Hz%n", frekuensi);
        System.out.printf("  Periode         : %.3f ms%n", getPeriode() * 1000);
        System.out.printf("  Amplitudo       : %.2f V%n", amplitudo);
        System.out.printf("  Peak to peak    : %.2f V%n", hitungPeakToPeak());
        System.out.printf("  RMS             : %.3f V%n", hitungRMS());
    }

    // Setiap gelombang punya rumus nilai yang beda.
    public abstract double getNilai(double waktu);
    public abstract double hitungRMS();
    public abstract String getNama();
}
