package id.ac.umtas.rafi.sistemperbankan;

public class RekeningDeposito extends RekeningBank {
    private int jangkaWaktuBulan;
    private double bungaPerBulan;

    public RekeningDeposito(String nomorRekening, String namaNasabah,
                             double saldo, int jangkaWaktuBulan, double bungaPerBulan) {
        super(nomorRekening, namaNasabah, saldo);
        this.jangkaWaktuBulan = jangkaWaktuBulan;
        this.bungaPerBulan = bungaPerBulan;
    }

    @Override
    public double hitungBunga() {
        return saldo * bungaPerBulan * jangkaWaktuBulan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.print("[DEPOSITO] ");
        super.tampilkanInfo();
        System.out.printf("  Jangka: %d bulan | Bunga/Bln: %.1f%% | Total Bunga: Rp %,.0f%n",
            jangkaWaktuBulan, bungaPerBulan * 100, hitungBunga());
    }

    public double cairkan() {
        double total = saldo + hitungBunga();
        System.out.printf("Deposito %s dicairkan: Rp %,.0f%n", getNomorRekening(), total);
        return total;
    }
}