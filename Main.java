/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel;
/**
 *
 * @author Daiva Kastara
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Reservasi Hotel ===");

        System.out.print("Nama Tamu: ");
        String nama = input.nextLine();

        System.out.print("Tipe Kamar (Standard/Deluxe/VIP): ");
        String tipe = input.nextLine();

        System.out.print("Lama Menginap (contoh: 2 atau 2 malam): ");
        String inputLama = input.nextLine();

        // ambil angka saja dari input
        int lama = Integer.parseInt(inputLama.replaceAll("[^0-9]", ""));

        double harga = 0;

        if (tipe.equalsIgnoreCase("Standard")) {
            harga = 200000;
        } else if (tipe.equalsIgnoreCase("Deluxe")) {
            harga = 350000;
        } else if (tipe.equalsIgnoreCase("VIP")) {
            harga = 500000;
        } else {
            System.out.println("Tipe kamar tidak valid!");
            return;
        }

        Hotel h = new Hotel(nama, tipe, lama, harga);

        System.out.println();
        h.pesanKamar();

        System.out.println();
        h.tampilkanDetail();

        System.out.println();
        h.checkOut();

        input.close();
    }
}