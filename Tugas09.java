import java.util.Scanner;

public class Tugas09 {
    
    static double hitungAngkaRekursif(double n) {
        Scanner sc = new Scanner(System.in);
        double bilangan;
        double total = 0;

        for (double i = n; i > 0; i--) {
            System.out.print("Masukkan angka ke-" + (int)(i) + ": ");
            bilangan = sc.nextDouble();

            if (n == 0) {
                return bilangan;
            } else {
                total = total + bilangan; 
            }
        }
        return total;

    }

    static double hitungAngkaIteratif(double n) {
        Scanner sc = new Scanner(System.in);
        double bilangan;
        double total = 0;

        for (double i = n; i > 0; i--) {
            System.out.print("Masukkan angka ke-" + (int)(i) + ": ");
            bilangan = sc.nextDouble();

            total = total + bilangan;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n;


        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        n = sc.nextDouble();

        System.out.println("Total dari " + (int)n + " angka yang dimasukkan adalah " + hitungAngkaRekursif(n));
        System.out.println("Total dari " + (int)n + " angka yang dimasukkan adalah " + hitungAngkaIteratif(n) + " (iteratif)");
    }
}
