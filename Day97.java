public class day97 {
    static void hitungMundur(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        hitungMundur(n - 1);
    }

    public static void main(String[] args) {
        // Day 97
        // method rekursif

        hitungMundur(5);
    }
}
