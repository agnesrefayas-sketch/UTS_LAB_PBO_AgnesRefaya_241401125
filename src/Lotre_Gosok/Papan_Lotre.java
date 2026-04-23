package Lotre_Gosok;

import java.util.Random;

public class Papan_Lotre {
    private final int BARIS = 4;
    private final int KOLOM = 5;

    private char[][] board = new char[BARIS][KOLOM];
    private boolean[][] opened = new boolean[BARIS][KOLOM];
    private int[][] data = new int[BARIS][KOLOM];

    public Papan_Lotre() {
        initBoard();
        generateBom();
    }

    private void initBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                board[i][j] = '*';
                opened[i][j] = false;
                data[i][j] = 0;
            }
        }
    }

    private void generateBom() {
        Random rand = new Random();
        int bom = 0;

        while (bom < 2) {
            int i = rand.nextInt(BARIS);
            int j = rand.nextInt(KOLOM);

            if (data[i][j] != 1) {
                data[i][j] = 1;
                bom++;
            }
        }
    }

    public boolean bukaKotak(int i, int j) {
        if (opened[i][j]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        opened[i][j] = true;

        if (data[i][j] == 1) {
            board[i][j] = 'X';
            return false;
        } else {
            board[i][j] = 'O';
            return true;
        }
    }

    public void tampilkanBoard() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean isMenang() {
        int aman = 0;

        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (opened[i][j] && data[i][j] == 0) {
                    aman++;
                }
            }
        }

        return aman == (BARIS * KOLOM - 2);
    }

    public void bukaSemua() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (data[i][j] == 1) {
                    board[i][j] = 'X';
                } else {
                    board[i][j] = 'O';
                }
            }
        }
    }

    public void tampilkanBomSaja() {
        for (int i = 0; i < BARIS; i++) {
            for (int j = 0; j < KOLOM; j++) {
                if (data[i][j] == 1) {
                    System.out.print("X ");
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}