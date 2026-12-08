import java.util.Scanner;

public class day99 {
    public static void main(String[] args) {
        // Day 99
        // deretan bolangan prima dari 1 sampai n
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan angka n : ");
        int n = in.nextInt();

        for (int i = 2; i < n; i++) {

            boolean prima = true;
            for (int p = 2; p < i; p++) {
                if (i % p == 0) {
                    prima = false;
                }
            }
            if (prima) {
                System.out.print(i + "  ");
            }
        }
    }
}
