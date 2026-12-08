import java.util.Scanner;

public class FibonacciRekursif {

    // Method rekursif untuk mencari nilai Fibonacci ke-n
    static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base case: F(0) = 0, F(1) = 1
        }
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive case
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah deret (N): ");
        int n = input.nextInt();

        System.out.println("Deretan Fibonacci (1 sampai " + n + "):");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        input.close();
    }
              }
