import java.util.Scanner;

public class day98 {
    public static int fibo(int n) {
        if (n <= 1) {
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }

    public static void main(String[] args) {
        // Day 98
        // Deretan fibonacci dari 1 sampai n dengan method rekursif

        System.out.print("Masukkan nilai n : ");
        Scanner in = new Scanner(System.in);

        int N = 10;

        for (int i = 1; i <= N; i++) {
            System.out.print(fibo(i) + " ");
        }
    }
}
