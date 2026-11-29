public class Day89 {
    static int jumlah ( int a, int b){
        int hasil = a+b;
        return hasil;

    }
    static String  sapa(String nama){
        return "Halo, "+ nama;

    }
public static void main(String[] args) {
    int total = jumlah(5,8);
    System.out.println("Hasil penjumlahan: "+total);
    String pesan = sapa("Hai Fahri");
    System.out.println(pesan);

}
    
      }
