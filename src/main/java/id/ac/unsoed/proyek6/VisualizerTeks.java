package id.ac.unsoed.proyek6;

// Menampilkan data sampel sebagai grafik ASCII di terminal
public class VisualizerTeks {

    public void tampilkanGrafik(double[] data) {
        System.out.println("\nGrafik sinyal:");

        for (int i = 0; i < data.length; i++) {
            int jumlahBintang = (int) (Math.abs(data[i]) * 10);

            System.out.printf("%2d | ", i);

            for (int j = 0; j < jumlahBintang; j++) {
                System.out.print("*");
            }

            System.out.printf(" (%.2f V)%n", data[i]);
        }
    }
}
