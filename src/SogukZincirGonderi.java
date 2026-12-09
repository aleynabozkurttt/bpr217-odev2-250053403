public class SogukZincirGonderi extends Gonderi {
    private int minSicaklik;

    public SogukZincirGonderi(String takipNo, String gonderen, String alici, double agirlikKg, int minSicaklik) {
        super(takipNo, gonderen, alici, agirlikKg);

        if (minSicaklik < -25 || minSicaklik > 8)
            throw new IllegalArgumentException("Sicaklik hatali");

        this.minSicaklik = minSicaklik;
    }

    @Override
    public double ucretHesapla() {
        if (minSicaklik < 0)
            return 140 + agirlikUcreti(10);
        return 100 + agirlikUcreti(10);
    }

    @Override
    public int teslimGunu() {
        return 2;
    }

    @Override
    public String toString() {
        return super.toString() + " Sicaklik: " + minSicaklik;
    }
}
