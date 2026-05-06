package id.ac.umtas.rafi.sistemperbankan;

public abstract class RekeningBank {
    private String nomorRekening;
    private String namaNasabah;
    protected double saldo;

    public RekeningBank(String nomorRekening, String namaNasabah, double saldo) {
        this.nomorRekening = nomorRekening;
        this.namaNasabah = namaNasabah;
        this.saldo = saldo;
    }

    public String getNomorRekening() { return nomorRekening; }
    public String getNamaNasabah()   { return namaNasabah; }
    public double getSaldo()          { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public abstract double hitungBunga();

    public void tampilkanInfo() {
        System.out.printf("No: %s | %s | Saldo: Rp %,.0f%n",
            nomorRekening, namaNasabah, saldo);
    }
}