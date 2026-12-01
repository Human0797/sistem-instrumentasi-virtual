package id.ac.unsoed.proyek6;

import java.util.ArrayList;

/*
 * Kelas utama instrumen.
 * ADC dan Timebase dibuat di dalam osiloskop (komposisi)
 * Probe dimasukkan dari luar (agregasi)
 */
public class OsiloskopDigital {
    private ModulADC adc;
    private TimebaseUnit timebase;
    private ArrayList<KanalProbe> daftarProbe;
    private VisualizerTeks visualizer;
    private AnalisisSinyal analisis;

    public OsiloskopDigital() {
        adc = new ModulADC(20);
        timebase = new TimebaseUnit(0.02);
        daftarProbe = new ArrayList<KanalProbe>();
        visualizer = new VisualizerTeks();
        analisis = new AnalisisSinyal();
    }

    public void tambahProbe(KanalProbe probe) {
        daftarProbe.add(probe);
    }

    public void hapusProbe(KanalProbe probe) {
        daftarProbe.remove(probe);
    }

    public void aturDurasi(double durasi) {
        timebase.setDurasi(durasi);
    }

    public void tampilkanSinyal(KanalProbe probe) {
        BentukGelombang sumber = probe.getSumber();

        // Durasi diatur tepat 1 periode. Jadi walaupun frekuensi diubah,
        // grafik tetap menampilkan 1 gelombang penuh dan RMS tetap akurat.
        aturDurasi(sumber.getPeriode());

        double[] data = adc.ambilSampel(sumber, timebase.getDurasi());

        System.out.println("\nKanal: " + probe.getNama());
        sumber.tampilkanParameterTeori();

        visualizer.tampilkanGrafik(data);
        analisis.tampilkanParameter(data);

        if (probe.getFilter() != null) {
            double[] hasilFilter = probe.getFilter().proses(data);

            System.out.println("\nFilter: " + probe.getFilter().getNama());
            visualizer.tampilkanGrafik(hasilFilter);
            analisis.tampilkanParameter(hasilFilter);
        }
    }
}
