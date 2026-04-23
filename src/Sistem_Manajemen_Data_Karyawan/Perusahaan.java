package Sistem_Manajemen_Data_Karyawan;

import java.util.ArrayList;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    public void tambahKaryawan(Karyawan karyawan) {
        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan berhasil ditambahkan!");
    }

    public void hapusKaryawan(String id) {
        Karyawan k = cariId(id);
        if (k != null) {
            daftarKaryawan.remove(k);
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }

    public void ubahPosisi(String id, String posisiBaru) {
        Karyawan k = cariId(id);
        if (k != null) {
            k.setPosisi(posisiBaru);
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }

    public void ubahGaji(String id, double gajiBaru) {
        Karyawan k = cariId(id);
        if (k != null) {
            if (gajiBaru < 0) {
                System.out.println("Gaji tidak boleh negatif!");
                return;
            }
            k.setGaji(gajiBaru);
            System.out.println("Gaji berhasil diubah.");
        } else {
            System.out.println("Karyawan tidak ditemukan.");
        }
    }

    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }

        for (Karyawan k : daftarKaryawan) {
            k.tampilkan();
        }
    }

    private Karyawan cariId(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equalsIgnoreCase(id)) {
                return k;
            }
        }
        return null;
    }
}