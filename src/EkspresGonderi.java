public class EkspresGonderi extends Gonderi {
    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {
        if (ayniGun)
            return 120 + agirlikUcreti(12);
        return 70 + agirlikUcreti(12);
    }

    @Override
    public int teslimGunu() {
        if (ayniGun)
            return 0;
        return 1;
    }

    @Override
    public String toString() {
        return super.toString() + " Ekspres " + ayniGun;
    }
}
