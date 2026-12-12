import java.util.Scanner;
import ui.Menu;
import service.BukuService;
import service.SearchingService;
import service.PeminjamanService;
import service.SortingService;
import service.LaporanService;
import service.FileService;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan = 0;

        do {
            Menu.tampilMenu();
            System.out.print("Masukkan pilihan Anda: ");
            pilihan = Integer.parseInt(input.nextLine());

            switch (pilihan) {
                case 1:
                    BukuService.tambahBuku();
                    break;
                case 2:
                    // Lihat Daftar Buku
                    BukuService.tampilkanBuku();
                    break;
                case 3:
                    // Cari Buku
                    SearchingService.cariBuku();
                    break;
                case 4:
                    // Ubah Buku
                    BukuService.ubahBuku();
                    break;
                case 5:
                    // Hapus Buku
                    BukuService.hapusBuku();
                    break;
                case 6:
                    // Pinjam Buku
                    PeminjamanService.pinjamBuku();
                    break;
                case 7:
                    // Kembalikan Buku
                    PeminjamanService.kembalikanBuku();
                    break;
                case 8:
                    // Urutkan Buku
                    SortingService.urutkanBuku();
                    break;
                case 9:
                    // Laporan Peminjaman
                    LaporanService.tampilkanLaporan();
                    break;
                case 10:
                    System.out.println("Terima kasih telah menggunakan sistem perpustakaan.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }

            FileService.simpanData();

        } while (pilihan != 10);   

        input.close();
    }
}