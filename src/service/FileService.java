package service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import config.Konstanta;
import data.DataPerpustakaan;

public final class FileService {
    private FileService() {
    }

    public static void simpanData() {
        try (PrintWriter penulisFile = new PrintWriter(Konstanta.NAMA_FILE)) {
            for (int i = 0; i < DataPerpustakaan.jumlahBuku; i++) {
                penulisFile.println(
                        DataPerpustakaan.daftarBuku[i].replace(";", ",") + ";"
                        + DataPerpustakaan.judul[i].replace(";", ",") + ";"
                        + DataPerpustakaan.penulis[i].replace(";", ",") + ";"
                        + DataPerpustakaan.tahun[i] + ";"
                        + DataPerpustakaan.stock[i] + ";"
                        + DataPerpustakaan.diPinjam[i]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Gagal menyimpan data.");
        }
    }

    public static void bacaData() {
        File file = new File(Konstanta.NAMA_FILE);
        if (!file.exists()) {
            return;
        }

        try (Scanner pembaca = new Scanner(file)) {
            while (pembaca.hasNextLine() && DataPerpustakaan.jumlahBuku < Konstanta.MAKS_BUKU) {
                String[] bagian = pembaca.nextLine().split(";");
                if (bagian.length != 6) {
                    continue; // lewati baris yang formatnya salah
                }

                try {
                    int i = DataPerpustakaan.jumlahBuku;
                    DataPerpustakaan.daftarBuku[i] = bagian[0];
                    DataPerpustakaan.judul[i] = bagian[1];
                    DataPerpustakaan.penulis[i] = bagian[2];
                    DataPerpustakaan.tahun[i] = Integer.parseInt(bagian[3]);
                    DataPerpustakaan.stock[i] = Integer.parseInt(bagian[4]);
                    DataPerpustakaan.diPinjam[i] = Integer.parseInt(bagian[5]);
                    DataPerpustakaan.jumlahBuku++;
                } catch (NumberFormatException e) {
                    System.out.println("Ada baris data yang rusak, dilewati.");
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membaca data.");
        }
    }
}