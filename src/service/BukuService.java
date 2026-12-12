package service;
import config.Konstanta;
import data.DataPerpustakaan;
import util.InputHelper;

public final class BukuService {
    private BukuService() {
    }

   
    // Method Cetak buku gunakan istilah DRY
    public static void cetakBuku(int index) {
        if (index < 0 || index >= DataPerpustakaan.jumlahBuku) {
            System.out.println("Index buku tidak valid.");
            return;
        }

        int jumlahTersedia = DataPerpustakaan.stock[index] - DataPerpustakaan.diPinjam[index];
        System.out.println("No - " + (index + 1) + ":");
        System.out.println("Kode Buku: " + DataPerpustakaan.daftarBuku[index]);
        System.out.println("Judul Buku: " + DataPerpustakaan.judul[index]);
        System.out.println("Penulis Buku: " + DataPerpustakaan.penulis[index]);
        System.out.println("Tahun Terbit: " + DataPerpustakaan.tahun[index]);
        System.out.println("Jumlah Stock Buku: " + DataPerpustakaan.stock[index]);  
        System.out.println("Jumlah Buku Dipinjam: " + DataPerpustakaan.diPinjam[index]);
        System.out.println("Jumlah Buku Tersedia: " + jumlahTersedia);
        System.out.println("---------------------------");
    }

    // tambah buku 
    public static void tambahBuku() {
        if (DataPerpustakaan.jumlahBuku >= Konstanta.MAKS_BUKU) {
            System.out.println("Kapasitas buku sudah penuh. Tidak dapat menambahkan buku baru.");
            return;
        }

        String kode = InputHelper.bacaString("Kode Buku : ");
        if(SearchingService.cariIndexKode(kode) != -1) {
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

    public static void tampilkanBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia.");
            return;
        }

        System.out.println("---------------------------");
        System.out.println("Daftar Buku:");

        for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
            cetakBuku(i);
        }
    }

    // ubah atau mengupdate buku
    public static void ubahBuku() {
        if (DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia.");
            return;
        }

        String kode = InputHelper.bacaString("Masukkan Kode Buku Yang Ingin Di Ubah: ");
        int index = SearchingService.cariIndexKode(kode);
        if (index == -1) {
            System.out.println("Buku dengan kode '" + kode + "' tidak ditemukan.");
            return;
        }

        cetakBuku(index);
        System.out.println("Masukkan data baru : ");
        System.out.println("-----------------------------");
        DataPerpustakaan.judul[index] = InputHelper.bacaString("Judul Buku Baru: ");
        DataPerpustakaan.penulis[index] = InputHelper.bacaString("Penulis Buku Baru: ");
        DataPerpustakaan.tahun[index] = InputHelper.bacaTahun("Tahun Terbit Baru: ");

        int stokBaru = InputHelper.bacaAngkaPositif("Jumlah Stock Buku Baru: ");
        while (stokBaru < DataPerpustakaan.diPinjam[index]) {
            System.out.println("Jumlah stock baru tidak boleh kurang dari jumlah buku yang sedang dipinjam (" + DataPerpustakaan.diPinjam[index] + "). Silakan masukkan jumlah stock baru yang valid.");
            stokBaru = InputHelper.bacaAngkaPositif("Jumlah Stock Buku Baru: ");
        }
        DataPerpustakaan.stock[index] = stokBaru;
        System.out.println("Buku berhasil diubah.");
    }


    // hapus atau delete buku
    public static void hapusBuku() {
        if(DataPerpustakaan.jumlahBuku == 0) {
            System.out.println("Tidak ada buku yang tersedia.");
            return;
        }

        String kode = InputHelper.bacaString("Masukkan Kode Buku Yang Ingin Di Hapus: ");
        int index = SearchingService.cariIndexKode(kode);
        if(index == -1) {
            System.out.println("Buku dengan kode '" + kode + "' tidak ditemukan.");
            return;
        }
 
        if (DataPerpustakaan.diPinjam[index] > 0) {
            System.out.println("Buku dengan kode '" + kode + "' tidak dapat dihapus karena sedang dipinjam.");
            return;
        }

        // Menghapus buku dengan menggeser elemen-elemen setelahnya ke kiri
        for (int i = index; i < DataPerpustakaan.jumlahBuku - 1; i++) {
            DataPerpustakaan.daftarBuku[i] = DataPerpustakaan.daftarBuku[i + 1];
            DataPerpustakaan.judul[i] = DataPerpustakaan.judul[i + 1];
            DataPerpustakaan.penulis[i] = DataPerpustakaan.penulis[i + 1];
            DataPerpustakaan.tahun[i] = DataPerpustakaan.tahun[i + 1];
            DataPerpustakaan.stock[i] = DataPerpustakaan.stock[i + 1];
            DataPerpustakaan.diPinjam[i] = DataPerpustakaan.diPinjam[i + 1];
        }
        DataPerpustakaan.jumlahBuku--;
        System.out.println("Buku dengan kode '" + kode + "' berhasil dihapus.");
    }
     
}


