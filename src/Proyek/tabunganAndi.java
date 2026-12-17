package Proyek;

import java.util.Scanner;

public class tabunganAndi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //input pengguna
        System.out.print("Masukkan nama barang: ");
        String namaBarang = input.nextLine();

        System.out.print("Harga barang: Rp");
        int hargaBarang = input.nextInt();

        System.out.print("Saldo tabungan awal: Rp");
        int tabunganAwal = input.nextInt();

        System.out.print("Uang tambahan minggu 1: Rp");
        int uangMinggu1 = input.nextInt();

        System.out.print("Uang tambahan minggu 2: Rp");
        int uangMinggu2 = input.nextInt();

        System.out.print("Uang bonus: Rp");
        int bonus = input.nextInt();

        //perhitungan
        int pemasukanBaru = uangMinggu1 + uangMinggu2 + bonus;
        int totalSaldo = tabunganAwal;
        totalSaldo += pemasukanBaru;

        //output
        System.out.println("Nama barang: "+ namaBarang +"\nHarga barang: Rp"+hargaBarang);
        System.out.println("Total pemasukan baru: Rp"+ pemasukanBaru);
        System.out.println("Saldo tabungan andi: Rp"+ totalSaldo);


        input.close();
    }
}
