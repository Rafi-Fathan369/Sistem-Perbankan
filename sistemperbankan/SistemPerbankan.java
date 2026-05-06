package id.ac.umtas.rafi.sistemperbankan;

import java.util.ArrayList;

public class SistemPerbankan {
    public static void main(String[] args) {

        // === SETUP NASABAH 1 ===
        Nasabah n1 = new Nasabah("N001", "Rafi Fathan Gandari");
        RekeningTabungan tab1 = new RekeningTabungan("TAB-001", "Rafi Fathan Gandari", 5000000, 0.03);
        RekeningDeposito dep1 = new RekeningDeposito("DEP-001", "Rafi Fathan Gandari", 20000000, 12, 0.005);
        n1.tambahRekening(tab1);
        n1.tambahRekening(dep1);

        // === SETUP NASABAH 2 ===
        Nasabah n2 = new Nasabah("N002", "Nada Sucihati");
        RekeningTabungan tab2 = new RekeningTabungan("TAB-002", "Nada Sucihati", 3000000, 0.03);
        RekeningDeposito dep2 = new RekeningDeposito("DEP-002", "Nada Sucihati", 10000000, 6, 0.005);
        n2.tambahRekening(tab2);
        n2.tambahRekening(dep2);

        // === INFO NASABAH 1 ===
        System.out.println("=== INFORMASI NASABAH ===");
        System.out.printf("ID: %s | Nama: %s | Total Rekening: %d%n",
            n1.getIdNasabah(), n1.getNama(), n1.getDaftarRekening().size());
        for (RekeningBank r : n1.getDaftarRekening()) {
            r.tampilkanInfo();
        }

        // === SIMULASI NASABAH 1 ===
        System.out.println("\n=== SIMULASI TRANSAKSI NASABAH 1 ===");
        tab1.setor(2000000);
        tab1.setor(500000);
        tab1.setor(1000000);
        tab1.tarik(3000000);
        tab1.riwayatTransaksi();
        System.out.printf("Total Aset %s: Rp %,.0f%n", n1.getNama(), n1.totalAset());

        // === SIMULASI NASABAH 2 ===
        System.out.println("\n=== SIMULASI TRANSAKSI NASABAH 2 ===");
        double hasilCair = dep2.cairkan();
        tab2.setor(hasilCair);
        System.out.printf("Total Aset %s: Rp %,.0f%n", n2.getNama(), n2.totalAset());

        // === SEMUA REKENING (Polymorphism) ===
        System.out.println("\n=== DAFTAR SEMUA REKENING ===");
        ArrayList<RekeningBank> semuaRekening = new ArrayList<>();
        semuaRekening.addAll(n1.getDaftarRekening());
        semuaRekening.addAll(n2.getDaftarRekening());

        for (RekeningBank r : semuaRekening) {
            r.tampilkanInfo();
            System.out.printf("  Estimasi Bunga: Rp %,.0f%n", r.hitungBunga());
        }
    }
}