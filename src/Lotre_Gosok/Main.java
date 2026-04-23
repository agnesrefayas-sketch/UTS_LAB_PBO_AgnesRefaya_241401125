package Lotre_Gosok;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Papan_Lotre game = new Papan_Lotre();

        System.out.println("=== Welcome to E-Lottery Gosok ===");

        while (true) {
            game.tampilkanBoard();

            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int i = input.nextInt();
            int j = input.nextInt();

            if (i < 0 || i >= 4 || j < 0 || j >= 5) {
                System.out.println("Input tidak valid!");
                continue;
            }

            boolean aman = game.bukaKotak(i, j);

            if (!aman) {
                System.out.println("BOOM! Anda menemukan bom. Permainan berakhir.");
                System.out.println("Posisi bom:");
                game.tampilkanBomSaja();
                break;
            } else {
                System.out.println("Kotak Aman");
            }

            if (game.isMenang()) {
                System.out.println("Selamat! Anda menang!");
                game.bukaSemua();
                game.tampilkanBoard();
                break;
            }
        }
    }
}