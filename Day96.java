public class day96 {
    static double luas (double a) {
        double hasil = a * a;
        System.out.printf("Luas persegi dengan sisi %.0f adalah %.0f ",a,hasil);
        return hasil;
    }
    public static void main(String[] args) {
        // Day 96
        // Menghitung luas persegi dengan Method non-void berdasarkan parameter nya
        int sisi = 5;
        luas(sisi);
    }
}
