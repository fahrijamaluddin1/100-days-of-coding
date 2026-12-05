public class Day95 {
    static int tambah(int a, int b){
        return a + b;
    }
    static int kurang(int a,int b){
        return a-b;
    }
    static int kali (int a, int b){
        return a*b;
    }
    static double bagi(int a, int b){
        return (double) a/b;
    }

    public static void main(String[] args) {
        int x=10;
        int y = 4;
        System.out.println("penjumlahan: "+tambah(x, y));
        System.out.println("pengurangan: "+kurang(x, y));
        System.out.println("perkalian:"+kali(x, y));
        System.out.println("Pembagian"+bagi(x, y));
    }
          }
