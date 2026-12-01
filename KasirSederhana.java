import java.util.Scanner;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pilihan, jumlah, poinDidapat = 0;
        double harga = 0, totalBayar = 0, diskon = 0, uangBayar, kembalian;
        double tarifDiskon = 0;
        String namaBarang = "", statusMember = "Non-Member";
        char ulang, punyaMember;

        System.out.println("=========================================");
        System.out.println("               UISI MART                 ");
        System.out.println("=========================================");

        do {
            System.out.println("\nDaftar Menu:");
            System.out.println("1. Susu       - Rp 12.000");
            System.out.println("2. Roti       - Rp 8.000");
            System.out.println("3. Mie instan - Rp 3.500");
            System.out.println("4. Sabun      - Rp 6.500");
            System.out.println("5. Teh botol  - Rp 5.000");
            System.out.println("-----------------------------------------");

            System.out.print("Pilih nomor menu (1-5): ");
            pilihan = input.nextInt();

            System.out.print("Masukkan jumlah beli  : ");
            jumlah = input.nextInt();

            switch (pilihan) {
                case 1:
                    namaBarang = "Susu";
                    harga = 12000;
                    break;
                case 2:
                    namaBarang = "Roti";
                    harga = 8000;
                    break;
                case 3:
                    namaBarang = "Mie instan";
                    harga = 3500;
                    break;
                case 4:
                    namaBarang = "Sabun";
                    harga = 6500;
                    break;
                case 5:
                    namaBarang = "Teh botol";
                    harga = 5000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    harga = 0;
                    break;
            }

            if (harga > 0) {
                double subtotal = harga * jumlah;
                totalBayar += subtotal;
                System.out.println("Ditambahkan: " + namaBarang + " x" + jumlah + " = Rp " + (int) subtotal);
            }

            System.out.print("\nTambah barang lain? (y/t): ");
            ulang = input.next().charAt(0);

        } while (ulang == 'y' || ulang == 'Y');

        System.out.print("\nApakah memiliki kartu member? (y/t): ");
        punyaMember = input.next().charAt(0);

        if (punyaMember == 'y' || punyaMember == 'Y') {
            statusMember = "Member";
            poinDidapat = 10;
            if (totalBayar >= 50000) {
                tarifDiskon = 0.15;
            } else {
                tarifDiskon = 0.05;
            }
        } else {
            statusMember = "Non-Member";
            poinDidapat = 0;
            if (totalBayar >= 50000) {
                tarifDiskon = 0.10;
            } else {
                tarifDiskon = 0.0;
            }
        }

        diskon = totalBayar * tarifDiskon;
        double totalAkhir = totalBayar - diskon;

        System.out.println("\n===========================================");
        System.out.println("             STRUK PEMBAYARAN              ");
        System.out.println("===========================================");
        System.out.println("Status Member : " + statusMember);
        System.out.println("Poin Didapat  : " + poinDidapat + " poin");
        System.out.println("Total Belanja : Rp " + (int) totalBayar);
        System.out.println("Diskon (" + (int) (tarifDiskon * 100) + "%)  : Rp " + (int) diskon);
        System.out.println("Total Akhir   : Rp " + (int) totalAkhir);
        System.out.println("-----------------------------------------");

        do {
            System.out.print("Uang bayar    : Rp ");
            uangBayar = input.nextDouble();

            if (uangBayar < totalAkhir) {
                System.out.println("Uang tidak cukup! Kurang Rp " + (int) (totalAkhir - uangBayar));
            }
        } while (uangBayar < totalAkhir);

        kembalian = uangBayar - totalAkhir;
        System.out.println("Kembalian     : Rp " + (int) kembalian);
        System.out.println("======================================================");
        System.out.println("      TERIMA KASIH TELAH BERBELANJA DI UISI MART      ");
        System.out.println("======================================================");

        input.close();
    }
}