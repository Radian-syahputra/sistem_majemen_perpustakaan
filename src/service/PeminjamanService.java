package service;

import data.DataPerpustakaan;
import util.InputHelper;

public final class PeminjamanService {
    private PeminjamanService() {
    }


    public static void pinjamBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia untuk dipinjam.");
            return;
        }

        String kodeBuku = InputHelper.bacaString("Masukkan Kode Buku Yang Ingin Di Pinjam : ");
        int index = SearchingService.cariIndexKode(kodeBuku);
        if (index == -1) {
            System.out.println("Buku dengan kode '" + kodeBuku + "' tidak ditemukan.");
            return;
        }

        if (DataPerpustakaan.diPinjam[index] >= DataPerpustakaan.stock[index]) {
            System.out.println("Maaf, stok buku '" + DataPerpustakaan.judul[index] + "' sedang habis.");
            return;
        }

        DataPerpustakaan.diPinjam[index]++;
        System.out.println("Buku '" + DataPerpustakaan.judul[index] + "' berhasil dipinjam.");
    }

    public static void kembalikanBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia untuk dikembalikan.");
            return;
        }

        String kodeBuku = InputHelper.bacaString("Masukkan Kode Buku Yang Ingin Di Kembalikan : ");
        int index = SearchingService.cariIndexKode(kodeBuku);
        if (index == -1) {
            System.out.println("Buku dengan kode '" + kodeBuku + "' tidak ditemukan.");
            return;
        }

        if (DataPerpustakaan.diPinjam[index] <= 0) {
            System.out.println("Tidak ada buku '" + DataPerpustakaan.judul[index] + "' yang sedang dipinjam.");
            return;
        }

        DataPerpustakaan.diPinjam[index]--;

        System.out.println("Buku '" + DataPerpustakaan.judul[index] + "' berhasil dikembalikan.");
    }
}
