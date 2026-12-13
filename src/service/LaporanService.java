package service;

import data.DataPerpustakaan;

public final class LaporanService {
    private LaporanService() {
    }

    public static void tampilkanLaporan() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia.");
            return;
        }

        int totalStock = 0;
        int totalDipinjam = 0;

        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            totalStock += DataPerpustakaan.stock[i];
            totalDipinjam += DataPerpustakaan.diPinjam[i];
        }

        double persentaseDipinjam = 0;
        if (totalStock > 0) {
            persentaseDipinjam = ((double) totalDipinjam / totalStock) * 100;
        }

        System.out.println("=================== Laporan Perpustakaan =====================");
        System.out.println("Total Judul Buku: " + DataPerpustakaan.jumlahBuku);
        System.out.println("Total Stock Buku: " + totalStock);
        System.out.println("Total Buku Dipinjam: " + totalDipinjam);
        System.out.println("Total Buku Tersedia: " + (totalStock - totalDipinjam));
        System.out.printf("Persentase Buku Dipinjam: %.2f%%\n", persentaseDipinjam);
        System.out.println("===============================================================");
        
        System.out.println("\n Buku Yang Sedang Dipinjam:");
        if (totalDipinjam == 0) {
            System.out.println("Tidak ada buku yang sedang dipinjam.");
            return;
        }

        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            if (DataPerpustakaan.diPinjam[i] > 0) {
                System.out.println("- " + DataPerpustakaan.judul[i]+ " (" + DataPerpustakaan.diPinjam[i] + " eksemplar)");
            }
        }
    }
}
