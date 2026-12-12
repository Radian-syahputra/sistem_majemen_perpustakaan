package service;

import config.Konstanta;
import data.DataPerpustakaan;
import util.InputHelper;

public final class BukuService {
    private BukuService() {
    }

    // Linear search: mengembalikan index buku, atau -1 kalau tidak ada -> big O(n)
    public static int cariIndexKode(String Kode) {
        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            if (DataPerpustakaan.daftarBuku[i].equals(Kode)) {
                return i;
            }
        }
        return -1;
    }

    // tambah buku 
    public static void tambahBuku() {
        if (DataPerpustakaan.jumlahBuku >= Konstanta.MAKS_BUKU) {
            System.out.println("Kapasitas buku sudah penuh. Tidak dapat menambahkan buku baru.");
            return;
        }

        String kode = InputHelper.bacaString("Kode Buku : ");
        if(cariIndexKode(kode) != -1) {
            System.out.println("Kode buku sudah ada. Tidak dapat menambahkan buku baru.");
            return;
        }


        // Menambahkan buku baru ke dalam array
        int i = DataPerpustakaan.jumlahBuku;
        DataPerpustakaan.daftarBuku[i] = kode;
        DataPerpustakaan.judul[i] = InputHelper.bacaString("Judul Buku : ");
        DataPerpustakaan.penulis[i] = InputHelper.bacaString("Penulis Buku : ");  
        DataPerpustakaan.tahun[i] = InputHelper.bacaInt("Tahun Terbit : ");
        DataPerpustakaan.stock[i] = InputHelper.bacaAngkaPositif("Jumlah Stock Buku : ");
        DataPerpustakaan.diPinjam[i] = 0; // Inisialisasi jumlah buku yang dipinjam menjadi 0
        DataPerpustakaan.jumlahBuku++;

        System.out.println("Buku berhasil ditambahkan.");
    }
     
}
