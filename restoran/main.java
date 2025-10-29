package restoran;
import java.util.Scanner;
import java.util.ArrayList;

class menu {
    String nama;
    double harga;
    String kategori;

    private static double totalPesanan = 0;
    private static double subtotal = 0;
    private static double diskonjumlah = 0;
    private static boolean diskon = false;

    menu (String inputnama, double inputharga, String inputkategori){
        nama = inputnama;
        harga = inputharga;
        kategori = inputkategori;
        System.out.println("  " + nama +" Rp."+ harga);
    }
     public void pesan(ArrayList<menu> list) {
       list.add(this);
        totalPesanan += this.harga;
        subtotal += this.harga;
    }
    public static double getTotalPesanan() {
        return totalPesanan + (totalPesanan * 0.1) + 20000 - DapatDiskon();
    }
    public static double DapatDiskon() {
        if (!diskon && subtotal > 100000) {
            diskonjumlah = subtotal * 0.1;
            diskon = true;
        }
        return diskonjumlah;
    }
    
    public static double getSubtotal() {
        return subtotal;
    }
   
    @Override
    public String toString() {
        return nama + " - Rp." + harga + "\n";
    }
    
}

public class main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("-----------Berikut Menunya--------------");
        System.out.println("-------------Makanan---------------------");
        menu nasigoreng = new menu ("Nasi Goreng Spesial", 30000, "makanan");
        menu miegoreng = new menu ("Mie Goreng Singapura", 35000, "makanan");
        menu sotoayam = new menu ("Soto Ayam Wagyu", 50000, "makanan");
        System.out.println("-------------Minuman----------------------");
        menu esjeruk = new menu ("Es Jeruk Belanda", 15000, "minuman");
        menu esteh = new menu ("Es Teh Manis", 24000, "minuman");
        System.out.println("----------------------------------------");

        
        ArrayList <menu> listmenu = new ArrayList<menu>();

        // Pesan apa?
        System.out.print("Pilih menu yang ingin anda pesan: ");
        String pilihan = input.nextLine();

        if (pilihan.equalsIgnoreCase("Nasi Goreng Spesial")) {
            nasigoreng.pesan(listmenu);
        }
        else if (pilihan.equalsIgnoreCase("Mie Goreng Singapura")) {
            miegoreng.pesan(listmenu);
        }
         else if (pilihan.equalsIgnoreCase("Soto Ayam Wagyu")) {
            sotoayam.pesan(listmenu);
        }
         else if (pilihan.equalsIgnoreCase("Es Teh Manis")) {
            esteh.pesan(listmenu);
        }
         else if (pilihan.equalsIgnoreCase("Es Jeruk Belanda")) {
            esjeruk.pesan(listmenu);
        }
        else {
            System.out.println("Pilihan tidak valid");
           
        }
        System.out.println("----------------------------------------");
         pesanterus(listmenu, nasigoreng, miegoreng, sotoayam, esteh, esjeruk);

       
    }
    static void pesanterus(ArrayList<menu> listmenu, menu nasigoreng, menu miegoreng, 
                        menu sotoayam, menu esteh, menu esjeruk) {
         //pesan lagi?
        System.out.print("Apakah anda ingin memesan lagi? (ya/tidak): ");
        String pilihanmu = input.nextLine();
        if (pilihanmu.equalsIgnoreCase("ya")) {
            System.out.print("Pilih menu yang ingin anda pesan: ");
            String pilihan2 = input.nextLine();


            if (pilihan2.equalsIgnoreCase("Nasi Goreng Spesial")) {
                nasigoreng.pesan(listmenu);
            }
            else if (pilihan2.equalsIgnoreCase("Mie Goreng Singapura")) {
                miegoreng.pesan(listmenu); 
            }
            else if (pilihan2.equalsIgnoreCase("Soto Ayam Wagyu")) {
                sotoayam.pesan(listmenu);
            }
            else if (pilihan2.equalsIgnoreCase("Es Jeruk Belanda")) {
                esjeruk.pesan(listmenu);
            }
            else if (pilihan2.equalsIgnoreCase("Es Teh Manis")) {
                esteh.pesan(listmenu);
            }
            else {
                System.out.println("Pilihan tidak valid");
            }
            System.out.println("Anda memesan: \n"+listmenu);
            System.out.println("----------------------------------------");
            pesanterus(listmenu, nasigoreng, miegoreng, sotoayam, esteh, esjeruk);
        } else {
            

            if (menu.getSubtotal() > 50000) {
            System.out.println("Selamat! anda mendapatkan kesempatan untuk membeli satu minuman gratis satu!");
            System.out.print("Apakah anda ingin membeli minuman untuk buy 1 get 1 free? (ya/tidak): ");
            String YesorNo = input.nextLine();
            if (YesorNo.equalsIgnoreCase("ya")) {
                System.out.print("Pilih minuman yang inginkan: ");
                String buy1get1 = input.nextLine();
                if (buy1get1.equalsIgnoreCase("Es Teh Manis")) {
                    esteh.pesan(listmenu);
                    System.out.print("Anda mendapatkan ");
                    listmenu.add(new menu("Es Teh Manis (Gratis)", 0, "minuman"));
                } else if (buy1get1.equalsIgnoreCase("Es Jeruk Belanda")) {
                    esjeruk.pesan(listmenu);
                    System.out.print("Anda mendapatkan ");
                    listmenu.add(new menu("Es Jeruk Belanda (Gratis)", 0, "minuman"));
                } else {
                    System.out.println("Pilihan tidak valid");
                }
             }
            
        }
        System.out.println("Terima kasih telah memesan di restoran kami!");
            System.out.println("----------------------------------------");

            menu.DapatDiskon();

            System.out.println("Anda memesan: \n"+listmenu);
              System.out.println("----------------------------------------");
            System.out.println("Pajak 10% + biaya layanan Rp.20.000");
              System.out.println("----------------------------------------");
            System.out.println("Diskon 10% untuk pembelian di atas Rp.100.000");
            System.out.println("----------------------------------------");
            System.out.println("Total akhir: Rp. " + (int) menu.getTotalPesanan());
        
        }
    
    }
}