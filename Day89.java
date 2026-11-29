public class day89 {

    public int luas (int sisi){
        int luas = sisi*sisi;
        return luas;
    }
    public static void main(String[] args) {
        // Day 89
        // method non void  (mengembalikan/return nilai)
        int sisi = 5;
        day89 ob = new day89();

        //Contoh method luas mengembalikan hasil luas menggunakan return luas
        System.out.println("Luas persegi dengan sisi "+sisi+" = "+ob.luas(sisi));
    }
}
