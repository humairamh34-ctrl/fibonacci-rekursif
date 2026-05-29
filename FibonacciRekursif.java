import java.util.Scanner;

public class FibonacciRekursif {

    // Method Rekursif untuk mencari nilai Fibonacci ke-n
    public static int cariFibonacci(int n) {
        // Base case: jika n adalah 0 atau 1, kembalikan nilai n itu sendiri
        if (n == 0 || n == 1) {
            return n;
        }
        // Recursion case: Penjumlahan dari dua angka Fibonacci sebelumnya
        else {
            return cariFibonacci(n - 1) + cariFibonacci(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM DERET FIBONACCI REKURSIF ===");
        
        // Input jumlah deret dari user
        System.out.print("Masukkan jumlah deret Fibonacci yang diinginkan: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah deret harus lebih besar dari 0!");
        } else {
            System.out.println("\n*** Deret Fibonacci (" + jumlah + " angka) ***");
            
            // Perulangan untuk mencetak setiap angka di dalam deret menggunakan rekursif
            for (int i = 0; i < jumlah; i++) {
                System.out.print(cariFibonacci(i) + " ");
            }
            System.out.println(); // Membuat baris baru di akhir deret
        }

        input.close();
    }
}
