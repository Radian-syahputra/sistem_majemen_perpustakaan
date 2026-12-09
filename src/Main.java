import java.util.Scanner;
import ui.Menu;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        do {
            Menu.tampilMenu();
            System.out.print("Masukkan pilihan Anda: ");
            pilihan = Integer.parseInt(scanner.nextLine());

            switch (pilihan) {
                case 1:
                    // Tambah Buku
                    break;
                case 2:
                    // Lihat Daftar Buku
                    break;
                case 3:
                    // Cari Buku
                    break;
                case 4:
                    // Ubah Buku
                    break;
                case 5:
                    // Hapus Buku
                    break;
                case 6:
                    // Pinjam Buku
                    break;
                case 7:
                    // Kembalikan Buku
                    break;
                case 8:
                    // Urutkan Buku
                    break;
                case 9:
                    // Laporan Peminjaman
                    break;
                case 10:
                    System.out.println("Terima kasih telah menggunakan sistem perpustakaan.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (pilihan != 10);   
    }
}