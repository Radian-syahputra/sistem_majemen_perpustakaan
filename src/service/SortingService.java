package service;

import data.DataPerpustakaan;
import util.InputHelper;


public final class SortingService {
    private SortingService() {
    }

    // Bubble Sort-> big O(n^2)
    public static void urutkanBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia untuk diurutkan.");
            return;
        }

        System.out.println("Pilih metode pengurutan:");
        System.out.println("1. Urutkan berdasarkan Judul (Ascending)");
        System.out.println("2. Urutkan berdasarkan Tahun (Lama ke Baru)");
        int pilihan = InputHelper.bacaPilihan(1, 2);

        for (int i = 0; i < DataPerpustakaan.jumlahBuku - 1; i++) {
            for (int j = 0; j < DataPerpustakaan.jumlahBuku - i - 1; j++) {
                boolean perluTukar = false;
                if (pilihan == 1) {
                    perluTukar = DataPerpustakaan.judul[j].compareToIgnoreCase(DataPerpustakaan.judul[j + 1]) > 0;
                } else if (pilihan == 2) {
                    perluTukar = DataPerpustakaan.tahun[j] < DataPerpustakaan.tahun[j + 1];
                }
                if (perluTukar) {
                    // Tukar buku
                    tukarBuku(j, j + 1);
                }
            }
        }

        System.out.println("Buku berhasil diurutkan.");
        BukuService.tampilkanBuku();
    }

    // Metode untuk menukar dua buku dalam array
    private static void tukarBuku(int index1, int index2) {
        String tempKode = DataPerpustakaan.daftarBuku[index1];
        DataPerpustakaan.daftarBuku[index1] = DataPerpustakaan.daftarBuku[index2];
        DataPerpustakaan.daftarBuku[index2] = tempKode;

        String tempJudul = DataPerpustakaan.judul[index1];
        DataPerpustakaan.judul[index1] = DataPerpustakaan.judul[index2];
        DataPerpustakaan.judul[index2] = tempJudul;

        String tempPenulis = DataPerpustakaan.penulis[index1];
        DataPerpustakaan.penulis[index1] = DataPerpustakaan.penulis[index2];
        DataPerpustakaan.penulis[index2] = tempPenulis;

        int tempTahun = DataPerpustakaan.tahun[index1];
        DataPerpustakaan.tahun[index1] = DataPerpustakaan.tahun[index2];
        DataPerpustakaan.tahun[index2] = tempTahun;

        int tempStock = DataPerpustakaan.stock[index1];
        DataPerpustakaan.stock[index1] = DataPerpustakaan.stock[index2];
        DataPerpustakaan.stock[index2] = tempStock;

        int tempDiPinjam = DataPerpustakaan.diPinjam[index1];
        DataPerpustakaan.diPinjam[index1] = DataPerpustakaan.diPinjam[index2];
        DataPerpustakaan.diPinjam[index2] = tempDiPinjam;
    }
    
}
