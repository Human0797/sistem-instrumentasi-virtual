package id.ac.unsoed.proyek6;

public class HighPassFilter implements FilterSinyal {

    @Override
    public double[] proses(double[] data) {
        double[] hasil = new double[data.length];

        if (data.length == 0) {
            return hasil;
        }

        // high-pass: menonjolkan perubahan sinyal.
        double alpha = 0.8;
        hasil[0] = 0;

        for (int i = 1; i < data.length; i++) {
            hasil[i] = alpha * (hasil[i - 1] + data[i] - data[i - 1]);
        }

        return hasil;
    }

    @Override
    public String getNama() {
        return "High-pass";
    }
}
