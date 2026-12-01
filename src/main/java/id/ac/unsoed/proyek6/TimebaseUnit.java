package id.ac.unsoed.proyek6;

// Mengatur lama waktu pengambilan sinyal
public class TimebaseUnit {
    private double durasi;

    public TimebaseUnit(double durasi) {
        setDurasi(durasi);
    }

    public void setDurasi(double durasi) {
        if (durasi <= 0) {
            throw new IllegalArgumentException("Durasi harus lebih dari 0.");
        }
        this.durasi = durasi;
    }

    public double getDurasi() {
        return durasi;
    }
}
