package Sistem_Parkir_ParkirChan;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Kendaraan> daftar = new ArrayList<>();

        char lanjut = 'y';
        int totalBiaya = 0;

        do {
            System.out.print("\nenter vehicle type (motor/mobil/truk) : ");
            String jenis = input.nextLine();

            System.out.print("enter duration (manual/time) : ");
            String metode = input.nextLine();

            int durasi = 0;

            if (metode.equalsIgnoreCase("manual")) {
                System.out.print("enter duration (in hour): ");
                durasi = input.nextInt();
                input.nextLine();
            } else if (metode.equalsIgnoreCase("time")) {
                System.out.print("enter entry time: ");
                int masuk = input.nextInt();

                System.out.print("enter exit time: ");
                int keluar = input.nextInt();
                input.nextLine();

                if (keluar <= masuk) {
                    System.out.println("invalid time!");
                    continue;
                }

                durasi = keluar - masuk;
            }

            Kendaraan k = new Kendaraan(jenis, durasi);
            daftar.add(k);
            totalBiaya += k.getBiaya();

            k.tampilkan();

            System.out.print("add another vehicle?(y/n): ");
            lanjut = input.nextLine().toLowerCase().charAt(0);

        } while (lanjut == 'y');

        System.out.println("\nfinal report");
        System.out.println("Total vehicle final : " + daftar.size());
        System.out.println("total parking fees final : Rp " + totalBiaya);
        System.out.println("thankyou");
    }
}