public class day91 {
    //Contoh method non-void
    public int tambah (int a,int b){
        int hasil = a + b;
        return hasil; //INI return yaitu mengembalikan nilai hasil ke method tambah
    }


    public static void main(String[] args) {
        // Day 91
        // return

        day91 objek = new day91();
        int a = 18;
        int b = 67;

        
        System.out.println("===== METHOD NON-VOID =====");
        System.out.printf("Hasil dari %d + %d = %d",a,b,objek.tambah(a, b));
    }
}
