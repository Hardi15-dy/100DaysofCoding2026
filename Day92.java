public class day92 {
    public static void main(String[] args) {
        // Day 92
        // method ceil(),floor(),dan round()

        //ceil() -> nilai di paksa bulat ke atas
        System.out.println("Method ceil() yaitu memaksa membulatkan nilai ke atas");
        double c = Math.ceil(2.1);
        System.out.println("angka 2.1 di bulatkan paksa ke atas "+c);
        double e = Math.ceil(2.9);
        System.out.println("angka 2.9 di bulatkan paksa ke atas "+e);
        
        
        System.out.println("====================\n\n");
        
        //floor() -> nilai di paksa bulat ke bawah
        System.out.println("Method floor() yaitu memaksa membulatkan nilai ke bawah");
        double f = Math.floor(6.1);
        System.out.println("angka 6.1 di bulatkan paksa ke bawah " +f);
        double l = Math.floor(6.9);
        System.out.println("angka 6.9 di bulatkan paksa ke bawah " +l);
        
        
        System.out.println("====================\n\n");
        
        //round() -> jika di belakang koma > 5 = maka di bulatkan ke atas
        //round() -> jika di belakang koma < 5 = maka di bulatkan ke bawah
        System.out.println("Method floor() yaitu jika di belakang koma >=5 = maka di bulatkan ke atas\njika di belakang koma <5 = maka di bulatkan ke bawah");
        float r = Math.round(9.6);
        float o = Math.round(9.4);
        System.out.println("angka 9.6 di bulatkan paksa ke atas " +r);
        System.out.println("angka 9.4 di bulatkan paksa ke bawah " +o);
    }
}
