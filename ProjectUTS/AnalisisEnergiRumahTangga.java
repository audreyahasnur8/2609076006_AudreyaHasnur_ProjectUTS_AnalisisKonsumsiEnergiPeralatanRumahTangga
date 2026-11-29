import java.util.Scanner;

/**
 * Program Analisis Konsumsi Energi Peralatan Rumah Tangga
 * Mata Kuliah : Algoritma Pemrograman - Teknik Elektro
 * Bahasa      : Java
 */
public class AnalisisEnergiRumahTangga {

    static final int MAKS_ALAT = 10;            // jumlah peralatan maksimum
    static final int HARI_PER_BULAN = 30;       // asumsi 1 bulan = 30 hari
    static final double BATAS_RENDAH = 100.0;   // kWh/bulan
    static final double BATAS_SEDANG = 300.0;   // kWh/bulan

    static Scanner input = new Scanner(System.in);
    static String[] nama = new String[MAKS_ALAT];
    static double[] daya = new double[MAKS_ALAT];   // satuan Watt
    static double[] jam = new double[MAKS_ALAT];    // jam pemakaian per hari
    static int jumlah = 0;                          // jumlah peralatan tersimpan
    static double tarif = 1444.70;                  // Rp per kWh

    public static void main(String[] args) {
        int pilihan;
        do {
            tampilMenu();
            pilihan = bacaInt("Pilih menu (1-6): ");

            switch (pilihan) {
                case 1:
                    tambahPeralatan();
                    tekanEnter();
                    break;
                case 2:
                    tampilDaftar();
                    tekanEnter();
                    break;
                case 3:
                    analisisTotal();
                    tekanEnter();
                    break;
                case 4:
                    ubahTarif();
                    tekanEnter();
                    break;
                case 5:
                    tampilInfo();
                    tekanEnter();
                    break;
                case 6:
                    System.out.println("\nTerima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("[ERROR] Pilihan menu harus 1 sampai 6!");
                    tekanEnter();
            }
        } while (pilihan != 6);
    }

    static void tampilMenu() {
        System.out.println("\n====================================");
        System.out.println("  ANALISIS ENERGI RUMAH TANGGA");
        System.out.println("====================================");
        System.out.println("1. Tambah data peralatan");
        System.out.println("2. Tampilkan daftar & energi harian");
        System.out.println("3. Analisis total energi & biaya");
        System.out.println("4. Ubah tarif listrik");
        System.out.println("5. Informasi program");
        System.out.println("6. Keluar");
        System.out.println("------------------------------------");
    }

    static void tambahPeralatan() {
        if (jumlah >= MAKS_ALAT) {
            System.out.println("[ERROR] Data penuh! Maksimal " + MAKS_ALAT + " peralatan.");
            return;
        }
        System.out.println("\n--- Tambah Peralatan ke-" + (jumlah + 1) + " ---");
        nama[jumlah] = bacaNama("Nama peralatan          : ");
        daya[jumlah] = bacaDoublePositif("Daya (Watt, maks 10000) : ", 10000);
        jam[jumlah]  = bacaDoublePositif("Pemakaian (jam/hari)    : ", 24);
        jumlah++;
        System.out.println("Data berhasil disimpan.");
    }

    static void tampilDaftar() {
        if (jumlah == 0) {
            System.out.println("\n[INFO] Belum ada data. Pilih menu 1 terlebih dahulu.");
            return;
        }
        System.out.println("\n=========================================================");
        System.out.printf("%-3s %-18s %10s %10s %12s%n",
                "No", "Peralatan", "Daya (W)", "Jam/hari", "E (kWh/hari)");
        System.out.println("=========================================================");
        for (int i = 0; i < jumlah; i++) {
            double energi = hitungEnergiHarian(daya[i], jam[i]);
            System.out.printf("%-3d %-18s %10.1f %10.1f %12.3f%n",
                    (i + 1), nama[i], daya[i], jam[i], energi);
        }
        System.out.println("=========================================================");
    }

    static void analisisTotal() {
        if (jumlah == 0) {
            System.out.println("\n[INFO] Belum ada data. Pilih menu 1 terlebih dahulu.");
            return;
        }
        double totalHarian = 0;
        int idxTerbesar = 0;
        double energiTerbesar = hitungEnergiHarian(daya[0], jam[0]);

        for (int i = 0; i < jumlah; i++) {
            double e = hitungEnergiHarian(daya[i], jam[i]);
            totalHarian += e;
            if (e > energiTerbesar) {
                energiTerbesar = e;
                idxTerbesar = i;
            }
        }

        double totalBulanan = totalHarian * HARI_PER_BULAN;
        double biaya = totalBulanan * tarif;
        double persen = (energiTerbesar / totalHarian) * 100;

        String kategori;
        if (totalBulanan <= BATAS_RENDAH) {
            kategori = "RENDAH";
        } else if (totalBulanan <= BATAS_SEDANG) {
            kategori = "SEDANG";
        } else {
            kategori = "TINGGI";
        }

        System.out.println("\n========== HASIL ANALISIS ==========");
        System.out.printf("Jumlah peralatan     : %d unit%n", jumlah);
        System.out.printf("Total energi harian  : %.3f kWh%n", totalHarian);
        System.out.printf("Total energi bulanan : %.2f kWh (%d hari)%n", totalBulanan, HARI_PER_BULAN);
        System.out.printf("Tarif listrik        : Rp %,.2f / kWh%n", tarif);
        System.out.printf("Estimasi biaya/bulan : Rp %,.2f%n", biaya);
        System.out.printf("Kategori konsumsi    : %s%n", kategori);
        System.out.printf("Paling boros         : %s (%.3f kWh/hari, %.1f%% dari total)%n",
                nama[idxTerbesar], energiTerbesar, persen);
        System.out.println("====================================");

        if (kategori.equals("TINGGI")) {
            System.out.println("Saran: kurangi jam pemakaian " + nama[idxTerbesar] + " atau gunakan perangkat hemat energi.");
        }
    }

    static void ubahTarif() {
        System.out.printf("Tarif saat ini: Rp %,.2f / kWh%n", tarif);
        tarif = bacaDoublePositif("Tarif baru (Rp/kWh, maks 10000): ", 10000);
        System.out.println("Tarif berhasil diperbarui.");
    }

    static void tampilInfo() {
        System.out.println("\nProgram menghitung energi listrik peralatan rumah tangga.");
        System.out.println("Rumus   : E (kWh) = P (Watt) x t (jam) / 1000");
        System.out.println("Bulanan : E harian x " + HARI_PER_BULAN + " hari");
        System.out.println("Biaya   : E bulanan x tarif per kWh");
        System.out.println("Kategori: Rendah <= " + BATAS_RENDAH + " kWh, Sedang <= "
                + BATAS_SEDANG + " kWh, Tinggi > " + BATAS_SEDANG + " kWh per bulan");
    }

    static double hitungEnergiHarian(double dayaWatt, double jamPakai) {
        return dayaWatt * jamPakai / 1000.0;
    }

    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = input.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka bulat yang valid!");
            }
        }
    }

    static double bacaDoublePositif(String pesan, double maks) {
        while (true) {
            System.out.print(pesan);
            String s = input.nextLine().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(s);
                if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                    System.out.println("[ERROR] Masukkan angka yang valid!");
                } else if (nilai <= 0) {
                    System.out.println("[ERROR] Nilai harus lebih besar dari 0!");
                } else if (nilai > maks) {
                    System.out.println("[ERROR] Nilai melebihi batas maksimum (" + maks + ")!");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka yang valid!");
            }
        }
    }

    static String bacaNama(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = input.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("[ERROR] Nama tidak boleh kosong!");
        }
    }

    static void tekanEnter() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        input.nextLine();
    }
}