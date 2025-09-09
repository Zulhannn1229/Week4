package CekNilai;

import java.util.Scanner;

public class MainCekNIlai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai (0-100): ");
        int nilai = input.nextInt();

        // Validasi input
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid! Harus antara 0 - 100.");
            return;
        }

        // Panggil fungsi dari kelas CekNilai
        String status = CekNilai.cekStatus(nilai);
        char grade = CekNilai.cekGrade(nilai);

        // Tampilkan hasil
        System.out.println("Status: " + status);
        System.out.println("Grade : " + grade);
    }
}
