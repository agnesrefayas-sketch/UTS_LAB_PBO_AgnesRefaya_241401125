package Sistem_Parkir_ParkirChan;

public class Kendaraan {
    String jenis;
    int durasi;
    int biaya;

    public Kendaraan(String jenis, int durasi) {
        this.jenis = jenis;
        this.durasi = durasi;
        this.biaya = hitungBiaya();
    }

    private int hitungBiaya() {
        switch (jenis.toLowerCase()) {
            case "motor":
                return durasi * 2000;
            case "mobil":
                return durasi * 5000;
            case "truk":
                return durasi * 7000;
            default:
                return 0;
        }
    }

    public int getBiaya() {
        return biaya;
    }

    public void tampilkan() {
        System.out.println("\nparking summary");
        System.out.println("vehicle type : " + jenis);
        System.out.println("parking time : " + durasi + " hours(s)");
        System.out.println("total fee : rp " + biaya);
    }
}