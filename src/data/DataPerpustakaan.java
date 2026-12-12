package data;

import config.Konstanta;

public class DataPerpustakaan {
    private DataPerpustakaan() {
    }

    public static final String[] daftarBuku = new String[Konstanta.MAKS_BUKU];
    public static final String[] judul = new String[Konstanta.MAKS_BUKU];
    public static final String[] penulis = new String[Konstanta.MAKS_BUKU];

    public static int[] tahun = new int[Konstanta.MAKS_BUKU];
    public static int[] stock = new int[Konstanta.MAKS_BUKU];
    public static int[] diPinjam = new int[Konstanta.MAKS_BUKU];


    // Jumlah buku yang ada di perpustakaan
    public static int jumlahBuku = 0;
}
