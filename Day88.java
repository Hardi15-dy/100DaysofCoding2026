public class day88 {
    void sapa (String nama){
        System.out.printf("Hai %s selamat malam",nama);
    }

    public static void main(String[] args) {
        // Day 88
        // method void (Tanpa mengembalikan nilai)


        String nama = "Hardy";
        day88 objek = new day88();

        objek.sapa(nama);
        System.out.println();
    }
}
