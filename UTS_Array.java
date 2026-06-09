import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class UTS_Array
{
    public static void main(String[] args)
    {
        try (Scanner input = new Scanner(System.in)) 
        {
            // Format Rupiah
            Locale indonesia = Locale.forLanguageTag("id-ID");
            NumberFormat rupiah = NumberFormat.getCurrencyInstance(indonesia);

            // Array Menu dan Harga
            String[] menu = {"Soto","Rawon","Pecel","Bakso","Siomay"};
            int[] harga = {15000,20000,10000,12500,25000};

            System.out.println("==================================================");
            System.out.println("      PROGRAM ARRAY PEMESANAN MAKANAN");
            System.out.println("==================================================");
            System.out.println("      Nama        : Rama Eka Yudha");
            System.out.println("      NIM         : 250401010385");
            System.out.println("      Mata Kuliah : Struktur Data & Algoritma");
            System.out.println("==================================================");
            System.out.println("\nDAFTAR MENU MAKANAN");
            System.out.println("--------------------------------------------------");

            for (int i = 0; i < menu.length; i++) {
                System.out.printf("%d. %-10s : %s%n",
                        (i + 1),
                        menu[i],
                        rupiah.format(harga[i]));}

            System.out.println("--------------------------------------------------");
            System.out.print("Jumlah jenis makanan yang dipesan : ");
            int jumlahPesanan = input.nextInt();
            input.nextLine();
            int total = 0;
            System.out.println("\n================ RINCIAN PESANAN ================");

            for (int i = 1; i <= jumlahPesanan; i++) {
                System.out.println("\nPesanan Ke-" + i);
                System.out.print("Nama Makanan : ");
                String makanan = input.nextLine();
                System.out.print("Jumlah Porsi : ");
                int porsi = input.nextInt();
                
                input.nextLine();
                boolean ditemukan = false;

                for (int j = 0; j < menu.length; j++) 
                    {if (makanan.equalsIgnoreCase(menu[j])){
                        int subtotal = harga[j] * porsi;
                        System.out.println("--------------------------------------------");
                        System.out.println("Menu     : " + menu[j]);
                        System.out.println("Harga    : " + rupiah.format(harga[j]));
                        System.out.println("Porsi    : " + porsi);
                        System.out.println("Subtotal : " + rupiah.format(subtotal));
                        System.out.println("--------------------------------------------");
                        total += subtotal;
                        ditemukan = true;
                        break;}}
                    if (!ditemukan) {System.out.println("Menu tidak tersedia!");}}

            System.out.println("\n==================================================");
            System.out.println("TOTAL PEMBAYARAN");
            System.out.println("==================================================");
            System.out.println("Total : " + rupiah.format(total));
            System.out.println("==================================================");
            System.out.println("Terima kasih telah menggunakan program ini.");
            System.out.println("==================================================");
        }
    }
}
