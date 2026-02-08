package org.example;

public class TestIfElse {
    public static void main(String[] args) {
        System.out.println("==== TEST CASE IF-ELSE ===\n");
        contohSingleIf();
        contohIfElse();
        contohIfElseifElse();
        contohnestedIf();

    }

    static void contohSingleIf() {
        System.out.println("1. SINGLE IF");
        System.out.println(" Cek apakah Umur sudah 17 taun (boleh masuk Wahana Roler coaster)");

        int umur = 14;
        System.out.println(" Umur : " + umur);

        if (umur >= 17) {
            System.out.println(" Anda Boleh Naik Roler coaster");
        }
        System.out.println();
    }

    static void contohIfElse() {
        System.out.println("2.  IF- ELSE STATEMENT");
        System.out.println(" Cek kelulusan ujian ( nilai minimal 65)");

        int nilai = 80 ;
        System.out.println(" Nilai: " + nilai);

        if (nilai >= 70) {
            System.out.println("  LULUS - Selamat, Anda Berhasil!");
        } else {
            System.out.println("  TIDAK LULUS - Coba lagi tahun depan ");
        }
        System.out.println();
    }

    static void contohIfElseifElse() {
        System.out.println("3. IF-ELSE IF-ELSE");
        System.out.print(" Grade: ");

        int nilaiMahasiswa = 90;
        System.out.println("  Nilai: " + nilaiMahasiswa);
        System.out.println("  Grade: ");

        if (nilaiMahasiswa >= 85) {
            System.out.println("A - Sangat Baik");
        } else if (nilaiMahasiswa >= 75) {
            System.out.println("B - Baik");
        } else if (nilaiMahasiswa >= 65) {
            System.out.println("C - Cukup");
        } else if (nilaiMahasiswa >= 50) {
            System.out.println("D - Kurang");
        } else {
            System.out.println("E - Gagal");
        }
        System.out.println();
    }

    static void contohnestedIf() {
        int umur = 15;
        boolean punyaKtp = false;

        if (umur >= 17) {
            if (punyaKtp) {
                System.out.println(" Boleh nonton bioskop ");
            } else {
                System.out.println("Belom punya KTP, tidak boleh nonton bioskop");
            }
        } else {
            System.out.println("Umur belum cukup, tidak boleh  masuk bioskop");
        }
    }
}
