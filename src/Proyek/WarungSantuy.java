package Proyek;

public class WarungSantuy {
    public static void main(String[] args) {
        int saldoAwal = 100000;
        int totalBelanja = 0;

        // Tambah item pesanan
        int kopiSusu = 18000;
        int rotiBakar = 15000;
        totalBelanja = kopiSusu;
        totalBelanja += rotiBakar;
        System.out.println("Harga pesanan: " + totalBelanja);

        // Promo porsi
        int promo = 2;
        totalBelanja *= promo;
        System.out.println("Total harga promosi: " + totalBelanja);

        // Potongan Voucher
        int voucher = 6000;
        totalBelanja -= voucher;
        System.out.println("Potongan voucher: " + totalBelanja);

        // Patungan
        int patunganOrang = 2;
        totalBelanja /= patunganOrang;
        System.out.println("Patungan: " + totalBelanja);

        // Pembayaran & Cek recehan
        saldoAwal -= totalBelanja;
        System.out.println("Yang harus di bayar:  " + saldoAwal);

        saldoAwal %= 1000;
        System.out.println("Jumlah receh: " + saldoAwal);

    }
}
