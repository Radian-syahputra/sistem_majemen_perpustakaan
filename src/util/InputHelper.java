package util;

import java.util.Scanner;
import config.Konstanta;

public final class InputHelper {
    private static final Scanner input = new Scanner(System.in);

    private InputHelper() {

    }

    // Membaca teks, tidak boleh kosong
    public static String bacaString(String pesan) {
        String teks = "";
        do {
            System.out.print(pesan);
            teks = input.nextLine();
            if (teks.trim().isEmpty()) {
                System.out.println("Input tidak boleh kosong. Silakan coba lagi.");
            }
        } while (teks.trim().isEmpty());
        return teks;

    }

    // Membaca angka bulat
    public static int bacaInt(String pesan) {
        int angka = 0;
        boolean valid = false;
        do {
            try {
                angka = Integer.parseInt(bacaString(pesan));
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
            }
        } while (!valid);
        return angka;
    }

    // membaca pilihan
    public static int bacaPilihan(int min, int max) {
        int angka = min - 1;
        do {
            try {
                angka = Integer.parseInt(bacaString("Masukkan Pilihan Anda (" + min + "-" + max + "): ").trim());
                if (angka < min || angka > max) {
                    System.out.println("Pilihan harus antara " + min + " dan " + max + ". Silakan coba lagi.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
            }
        } while (angka < min || angka > max);
        return angka;
    }

    // Membaca angka positif dan boleh nol 0
    public static int bacaAngkaPositif(String pesan) {
        int angka = -1;
        do {
            angka = bacaInt(pesan);
            if (angka < 0) {
                System.out.println("Input harus berupa angka positif atau nol. Silakan coba lagi.");
            }
        } while (angka < 0);
        return angka;
    }

    // Membaca tahun
    public static int bacaTahun(String pesan) {
        int tahun = 0;
        do {
            try {
                tahun = bacaInt(pesan);
                if (tahun < Konstanta.TAHUN_MIN || tahun > Konstanta.TAHUN_MAX) {
                    System.out.println("Tahun harus antara " + Konstanta.TAHUN_MIN + " dan " + Konstanta.TAHUN_MAX
                            + ". Silakan coba lagi.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Silakan coba lagi.");
            }
        } while (tahun < Konstanta.TAHUN_MIN || tahun > Konstanta.TAHUN_MAX);
        return tahun;
    }

}
