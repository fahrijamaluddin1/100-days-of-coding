import java.util.Scanner;

public class Day99{

    static boolean isPrima(int angka) {
        if (angka < 2) {
            return false;
        }
        for (int i = 2; i * i <= angka; i++) {
            if (angka % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai N: ");
        int n = input.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + n + ":");
        for (int i = 1; i <= n; i++) {
            if (isPrima(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        input.close();
    }
}
