package id.ac.unsoed.proyek6;

/*
 * Interface adalah kontrak.
 * Semua filter harus memiliki method proses().
 */
public interface FilterSinyal {
    double[] proses(double[] data);
    String getNama();
}
