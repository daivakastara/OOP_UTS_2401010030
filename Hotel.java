/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hotel;
/**
 *
 * @author Daiva Kastara
 */
import java.text.NumberFormat;
import java.util.Locale;

public class Hotel {
    private String namaTamu;
    private String tipeKamar;
    private int lamaMenginap;
    private double hargaPerMalam;

    // Constructor
    public Hotel(String namaTamu, String tipeKamar, int lamaMenginap, double hargaPerMalam) {
        this.namaTamu = namaTamu;
        this.tipeKamar = tipeKamar;
        this.lamaMenginap = lamaMenginap;
        this.hargaPerMalam = hargaPerMalam;
    }

    public double hitungTotal() {
        return lamaMenginap * hargaPerMalam;
    }

    public void pesanKamar() {
        System.out.println("Kamar berhasil dipesan!");
    }

    public void checkOut() {
        System.out.println("Terima kasih sudah menginap :)");
    }

    public void tampilkanDetail() {
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

        System.out.println("=== Detail Reservasi ===");
        System.out.println("Nama Tamu     : " + namaTamu);
        System.out.println("Tipe Kamar    : " + tipeKamar);
        System.out.println("Lama Menginap : " + lamaMenginap + " malam");
        System.out.println("Harga/Malam   : " + rupiah.format(hargaPerMalam));
        System.out.println("Total Bayar   : " + rupiah.format(hitungTotal()));
    }
}