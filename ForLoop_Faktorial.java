package ForLoop;
import java.util.Scanner;

public class ForLoop_Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka untuk dihitung faktorialnya: ");
        int n = input.nextInt();

        int hasil = 1;

        for (int i = 1; i <= n; i++) {
            hasil *= i; // hasil = hasil * i
        }

        System.out.println("Faktorial dari " + n + " adalah " + hasil);

        input.close();
    }
}
