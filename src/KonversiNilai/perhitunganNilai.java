package KonversiNilai;

public class perhitunganNilai {
    public static void main(String[] args) {
        int skorTinggi = 1000;

        int skorUser = 512;

        double persentase = (double) skorUser / skorTinggi * 100.0d;

        System.out.println(persentase);
    }
}
