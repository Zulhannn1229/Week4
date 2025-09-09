package Kalkulator;

import java.util.Scanner;

public class MainKalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int x = input.nextInt();

        System.out.print("Masukkan angka kedua: ");
        int y = input.nextInt();

        System.out.println("\nPilih operasi:");
        System.out.println("1. Tambah");
        System.out.println("2. Kurang");
        System.out.println("3. Kali");
        System.out.println("4. Bagi");
        System.out.print("Pilihan: ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.println(x + " + " + y + " = " + Kalkulator.tambah(x, y));
                break;
            case 2:
                System.out.println(x + " - " + y + " = " + Kalkulator.kurang(x, y));
                break;
            case 3:
                System.out.println(x + " * " + y + " = " + Kalkulator.kali(x, y));
                break;
            case 4:
                System.out.println(x + " / " + y + " = " + Kalkulator.bagi(x, y));
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }

        input.close();
    }
}
