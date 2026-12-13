package service;

import data.DataPerpustakaan;
import util.InputHelper;

public final class SearchingService {
    private SearchingService() {
    }

    // Linear search: mengembalikan index buku, atau -1 kalau tidak ada -> big O(n)
    public static int cariIndexKode(String Kode) {
        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            if (DataPerpustakaan.daftarBuku[i].equalsIgnoreCase(Kode)) {
                return i;
            }
        }
        return -1;
    }
 
    public static void cariBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia.");
            return;
        }

        System.out.println("1. Cari Buku Berdasarkan Kode");
        System.out.println("2. Cari Buku Berdasarkan Judul");
        int pilihan = InputHelper.bacaPilihan(1, 2);
        String keyword = InputHelper.bacaString("Masukkan keyword pencarian: ");
        boolean ditemukan = false;

        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            boolean cocok;
            if (pilihan == 1) {
                cocok = DataPerpustakaan.daftarBuku[i].equalsIgnoreCase(keyword);
            } else {
                cocok = DataPerpustakaan.judul[i].toLowerCase().contains(keyword.toLowerCase());
            }

            if (cocok) {
                BukuService.cetakHeader();
            }
            BukuService.cetakBuku(i);
            ditemukan = true;
        }
        if (!ditemukan) {
            System.out.println("Buku dengan keyword '" + keyword + "' tidak ditemukan.");
        }

    }

}
