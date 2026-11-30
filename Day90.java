public class Day90 {
 static void sapa(String nama){
System.out.println("halo "+nama);
 }  
 static void kenal(String nama, int umur){
    System.out.println("nama saya "+nama+", umur "+umur+" tahun");

 } 
 static int kali(int a, int b){
return a*b;
 }
 public static void main(String[] args) {
    sapa("fahri");
    kenal("fahri", 19);
    System.out.println("Hasil perkalian:"+ kali(4, 6));
 }
      }
