public class day95 {
    static int tambah(int a, int b) {
        int hasil = a + b;
        System.out.printf("Hasil dari %d + %d = %d", a, b, hasil);
        return hasil;
    }

    static int kurang(int a, int b) {
        int hasil = a - b;
        System.out.printf("Hasil dari %d - %d = %d", a, b, hasil);
        return hasil;
    }

    static int kali(int a, int b) {
        int hasil = a * b;
        System.out.printf("Hasil dari %d * %d = %d", a, b, hasil);
        return hasil;
    }

    static double bagi(double a, double b) {
        double hasil = a / b;
        System.out.printf("Hasil dari %.2f / %.2f = %.2f", a, b, hasil);
        return hasil;
    }

    public static void main(String[] args) {
        // Day 95
        // menghitung penjumlahan, pengurangan, perkalian, dan permbagian dengan Method
        // non-void


        int a = 5;
        int b = 19;
        double c = 5;
        double d = 10;

        // memanggil masing masing method aritmatika
        tambah(a, b);
        System.out.println();
        kurang(a, b);
        System.out.println();
        kali(a, b);
        System.out.println();
        bagi(c, d);
    }
}
