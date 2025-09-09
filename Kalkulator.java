package Kalkulator;

public class Kalkulator {

    public static int tambah(int a, int b) {
        return a + b;
    }

    public static int kurang(int a, int b) {
        return a - b;
    }

    public static int kali(int a, int b) {
        return a * b;
    }

    public static double bagi(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Tidak bisa membagi dengan nol!");
            return 0;
        }
        return (double) a / b;
    }
}
