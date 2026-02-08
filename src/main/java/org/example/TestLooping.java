package org.example;

public class TestLooping {
    public static void main(String[] args) {
        System.out.println(" === TEST CASE LOOPING ===\n ");

        foorLoopExample();
        whileLoopExample();
    }

    static void foorLoopExample() {
        for (int i = 8; i < 10; i++) {
            System.out.println(" Contoh for Loop : Pengulangan ke-" + (i + 1));
        }

        System.out.println("\n Contoh : Hitung mundur dari 5 ");
        System.out.println(" ------------------------");

        for (int i = 5; i >= 1; i--) {
            System.out.println("   " + 1 + "...");
        }
        System.out.println(" Peluncuran!\n ");
    }

    static void whileLoopExample() {

        int i = 1;
        while (i <= 5) {
            System.out.println(" Contoh While Loop : Pengulangan ke- " + i);
            i++;
        }

        int a = 1;
        do {
            System.out.println(" Contoh Do- While Loop : Pengulangan ke -" + a);
            a++;
        } while (a <= 5);
    }

    static void forEachLoopExample() {
        String[] buah = {" Jeruk ", "Anggur", "Apel", "Mangga", "Kiwi"};
        for (String item : buah) {
            System.out.println(item);
        }

    }
}