package id.ac.umtas.rafi.sistemperbankan;

import java.util.ArrayList;

public class RekeningTabungan extends RekeningBank implements Transaksi {
    private double bungaPerTahun;
    private ArrayList<String> logTransaksi = new ArrayList<>();

    public RekeningTabungan(String nomorRekening, String namaNasabah,
                             double saldo, double bungaPerTahun) {
        super(nomorRekening, namaNasabah, saldo);
        this.bungaPerTahun = bungaPerTahun;
    }

    @Override
    public double hitungBunga() {
        return saldo * bungaPerTahun;
    }

    @Override
    public void tampilkanInfo() {
        System.out.print("[TABUNGAN] ");
        super.tampilkanInfo();
        System.out.printf("  Bunga/Tahun: %.0f%% | Estimasi Bunga: Rp %,.0f%n",
            bungaPerTahun * 100, hitungBunga());
    }

    @Override
    public void setor(double jumlah) {
        saldo += jumlah;
        logTransaksi.add(String.format("SETOR +Rp %,.0f", jumlah));
        System.out.printf("Setor Rp %,.0f -> Saldo: Rp %,.0f%n", jumlah, saldo);
    }

    public void tarik(double jumlah) {
        if (jumlah <= saldo) {
            saldo -= jumlah;
            logTransaksi.add(String.format("TARIK -Rp %,.0f", jumlah));
            System.out.printf("Tarik Rp %,.0f -> Saldo: Rp %,.0f%n", jumlah, saldo);
        } else {
            System.out.println("Saldo tidak mencukupi!");
        }
    }

    @Override
    public void riwayatTransaksi() {
        System.out.println("Riwayat Transaksi " + getNomorRekening() + ":");
        for (int i = 0; i < logTransaksi.size(); i++) {
            System.out.printf("[%d] %s%n", i + 1, logTransaksi.get(i));
        }
    }
}
