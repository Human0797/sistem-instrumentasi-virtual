package id.ac.unsoed.proyek6;

// Probe menghubungkan sumber gelombang ke osi
public class KanalProbe {
    private String nama;
    private BentukGelombang sumber;
    private FilterSinyal filter;

    public KanalProbe(String nama, BentukGelombang sumber) {
        this.nama = nama;
        this.sumber = sumber;
    }

    public String getNama() {
        return nama;
    }

    public BentukGelombang getSumber() {
        return sumber;
    }

    public void setSumber(BentukGelombang sumber) {
        this.sumber = sumber;
    }

    public void setFilter(FilterSinyal filter) {
        this.filter = filter;
    }

    public FilterSinyal getFilter() {
        return filter;
    }
}
