package org.example;

public class TestSwithCase {
    public static void main(String[] args) {
        System.out.println("=== TEST CASE SWITCH CASE ===\n");

        contohSwitchHari();
        contohSwitchBulan();
        contohSwitchmenu();
        contohSwitchNilai();
        contohSwitchTipeKendaraan();
    }


    static void contohSwitchHari() {
        System.out.println("1 SWITCH CASE - HARI DALAM SEMINGU");

        int nomorHari = 8;
        String namaHari;

        System.out.println("  Nomor hari: " + nomorHari);
        System.out.println(" Nama hari: ");

        switch (nomorHari) {
            case 1:
                System.out.println("Senin");
                break;
            case 2:
                System.out.println("Selasa");
                break;
            case 3:
                System.out.println("Rabu");
                break;
            case 4:
                System.out.println("Kamis");
                break;
            case 5:
                System.out.println("Jumat");
                break;
            default:
                System.out.println("Hari tidak valid");
        }
    }

    static void contohSwitchBulan() {
        System.out.println(" Switch case 1 - Nama bulan dalam setahun ");

        int nomerBulan = 7;
        String namaBulan;
        System.out.println(" Nomer Bulan:" + nomerBulan);
        System.out.println(" Nama Bulan: ");

        switch (nomerBulan) {
            case 1:
                System.out.println("Januari ");
                break;
            case 2:
                System.out.println("Februari");
                break;
            case 3:
                System.out.println("Maret");
                break;
            case 4:
                System.out.println("April");
                break;
            case 5:
                System.out.println("Mei");
                break;
            case 6:
                System.out.println("Juni");
                break;
            case 7:
                System.out.println(" Juli ");
                break;
            case 8:
                System.out.println("Agustus");
                break;
            case 9:
                System.out.println(" September ");
                break;
            case 10:
                System.out.println("Oktober");
                break;
            case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println(" Desember ");
                break;
            default:
                System.out.println("Bulan tidak valid");


        }

    }

    static void contohSwitchmenu() {
        System.out.println("Switch case - nomor menu");

        int nomerMenu = 1; // ganti angka untuk test
        System.out.println("Nomor Menu: " + nomerMenu);
        System.out.println("Menu:");

        switch (nomerMenu) {
            case 1:
                System.out.println("Menu Tambah");
                break;

            case 2:
                System.out.println("Menu Kurang");
                break;

            case 3:
                System.out.println("Menu Kali");
                break;

            case 4:
                System.out.println("Menu Bagi");
                break;

            case 0:
                System.out.println("Terima kasih, program selesai.");
                break;

            default:
                System.out.println("Menu tidak tersedia!");
        }
    }


    static void contohSwitchNilai() {
        System.out.println("=== Switch Case Nilai ===");

        int nilai = 85; // ubah nilainya untuk testing
        System.out.println("Nilai Angka: " + nilai);

        switch (nilai / 10) {
            case 10: // nilai 100
            case 9:  // 90–99
                System.out.println("Nilai Huruf: A");
                break;

            case 8:  // 80–89
                System.out.println("Nilai Huruf: B");
                break;

            case 7:  // 70–79
                System.out.println("Nilai Huruf: C");
                break;

            case 6:  // 60–69
                System.out.println("Nilai Huruf: D");
                break;

            default:
                System.out.println("Nilai Huruf: E");
        }


    }


    static void contohSwitchTipeKendaraan() {
        System.out.println("=== Switch Case Kendaraan ===");

        int kodeKendaraan = 2; // ubah untuk testing
        System.out.println("Kode Kendaraan: " + kodeKendaraan);

        switch (kodeKendaraan) {
            case 1:
                System.out.println("Jenis Kendaraan: Motor");
                break;

            case 2:
                System.out.println("Jenis Kendaraan: Mobil");
                break;

            case 3:
                System.out.println("Jenis Kendaraan: Bus");
                break;

            case 4:
                System.out.println("Jenis Kendaraan: Truk");
                break;

            case 0:
                System.out.println("Keluar dari program");
                break;

            default:
                System.out.println("Kode kendaraan tidak tersedia!");
        }
    }

}












