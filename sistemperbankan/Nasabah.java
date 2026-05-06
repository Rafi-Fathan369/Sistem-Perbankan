package id.ac.umtas.rafi.sistemperbankan;

import java.util.ArrayList;

public class Nasabah {
    private String idNasabah;
    private String nama;
    private ArrayList<RekeningBank> daftarRekening = new ArrayList<>();

    public Nasabah(String idNasabah, String nama) {
        this.idNasabah = idNasabah;
        this.nama = nama;
    }

    public void tambahRekening(RekeningBank r) {
        daftarRekening.add(r);
    }

    public double totalAset() {
        double total = 0;
        for (RekeningBank r : daftarRekening) {
            total += r.getSaldo();
        }
        return total;
    }

    public ArrayList<RekeningBank> getDaftarRekening() { return daftarRekening; }
    public String getIdNasabah() { return idNasabah; }
    public String getNama()      { return nama; }
}