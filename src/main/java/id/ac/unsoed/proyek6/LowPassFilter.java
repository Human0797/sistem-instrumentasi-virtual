package id.ac.unsoed.proyek6;

public class LowPassFilter implements FilterSinyal {

    @Override
    public double[] proses(double[] data) {
        double[] hasil = new double[data.length];

        if (data.length == 0) {
            return hasil;
        }

        // nilai keluaran tergantung perubahan input
        double alpha = 0.25;
        hasil[0] = data[0];

        for (int i = 1; i < data.length; i++) {
            hasil[i] = hasil[i - 1] + alpha * (data[i] - hasil[i - 1]);
        }

        return hasil;
    }

    @Override
    public String getNama() {
        return "Low-pass";
    }
}
