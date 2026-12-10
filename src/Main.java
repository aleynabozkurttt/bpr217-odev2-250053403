public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | Aleyna Bozkurt | 250053403");

        Gonderi[] gonderiler = {
            new StandartGonderi("KG000001", "Ali", "Ayse", 2),
            new StandartGonderi("KG000002", "Can", "Ece", 3),
            new EkspresGonderi("KG000003", "Ahmet", "Elif", 2, true),
            new EkspresGonderi("KG000004", "Mert", "Zeynep", 4, false),
            new SogukZincirGonderi("KG000005", "Deniz", "Efe", 5, -10),
            new SogukZincirGonderi("KG000006", "Burak", "Selin", 3, 5),
            new UluslararasiGonderi("KG000007", "Ali", "Ece", 2, "Almanya", 50),
            new UluslararasiGonderi("KG000008", "Can", "Elif", 4, "Fransa", 80)
        };

        double toplam = 0;
        double toplamGun = 0;
        Gonderi enPahali = gonderiler[0];

        for (Gonderi gonderi : gonderiler) {
            gonderi.etiketYazdir();
            toplam += gonderi.ucretHesapla();
            toplamGun += gonderi.teslimGunu();

            if (gonderi.ucretHesapla() > enPahali.ucretHesapla())
                enPahali = gonderi;
        }

        System.out.println("Toplam ciro: " + toplam);
        System.out.println("En pahali: " + enPahali.getTakipNo());
        System.out.println("Ortalama teslim: " + toplamGun / gonderiler.length);

        int sayac = 0;

        for (Gonderi gonderi : gonderiler) {
            if (gonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderi;
                if (ekspres.isAyniGun())
                    sayac++;
            }
        }

        System.out.println("Ayni gun teslim: " + sayac);
        System.out.println("Indirimli ucret: " + gonderiler[0].ucretHesapla(15));

        // new Gonderi("KG000001", "Ali", "Ayse", 2);
    }
}
