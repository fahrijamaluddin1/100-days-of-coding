public class Day94 {
  static void garis(int panjang ){
    for (int i = 0; i < panjang; i++) {
        System.out.print("=");
        
    }System.out.println();
  }
  static void nama(String nama){
    System.out.println("Nama:  "+nama);

  }
  public static void main(String[] args) {
    garis(20);
    nama("Fahri jamaluddin");
    garis(10);
  }
}
