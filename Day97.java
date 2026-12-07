public class Day97 {
    static int faktorial(int n){
        if (n==1) {
            return 1;

            
        }
        return n* faktorial(n-1);
    }
    static void Mundur(int n ){
        if (n==0) {
            System.out.println("selesai ");
            return ;
            
        }
        System.out.println(n);
        Mundur(n-1);
    }
         public static void main(String[] args){
            System.out.println("Faktorial 5="+faktorial(5));
         }
    
}
