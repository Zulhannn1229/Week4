package CekNilai;

public class CekNilai {

    // Fungsi untuk cek status lulus atau tidak
    public static String cekStatus(int nilai) {
        if (nilai >= 60) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    // Fungsi untuk cek grade
    public static char cekGrade(int nilai) {
        if (nilai >= 85 && nilai <= 100) {
            return 'A';
        } else if (nilai >= 70) {
            return 'B';
        } else if (nilai >= 60) {
            return 'C';
        } else if (nilai >= 50) {
            return 'D';
        } else if (nilai >= 0) {
            return 'E';
        } else {
            return '-'; // nilai tidak valid
        }
    }
}
