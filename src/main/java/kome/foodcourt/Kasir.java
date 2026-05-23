/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kome.foodcourt;

/**
 *
 * @author inah
 */
import java.util.Scanner;

public class Kasir {
    Menu[] katalog = new Menu[5];
    Scanner input = new Scanner(System.in);
    Orderan orderanBaru = new Orderan();
    
    public Kasir(){
        katalog[0] = new Menu("Tempura", 15000, true);
        katalog[1] = new Menu("Ramen", 25000, true);
        katalog[2] = new Menu("Coto Makassar", 15000, true);
        katalog[3] = new Menu("Crossaint", 20000, false);
        katalog[4] = new Menu("Arem-Arem", 5000, true);
    }
    
    public void tampilkanMenu(){
        for(int i = 0; i < 5; i++){
            System.out.println("["+(i+1)+"]");
            katalog[i].cetakMenu();
        }
    }
    
    public void ambilPesanan(){
        
        
        tampilkanMenu();
        
        int i = 1;
        boolean choose = true;
        while(choose){
            System.out.println("Menu : ");
            int pesanan = input.nextInt();
            input.nextLine();
            
            if(pesanan >= 1 && pesanan <= katalog.length ){
                
                Menu menuTerpilih = katalog[pesanan-1];
                
                orderanBaru.tambahMenuKeStruk(menuTerpilih);
                
                System.out.println(">>> Berhasil Menambahkan Menu !");
            }else{
                System.out.println("Nomor Menu Tidak Valid ! ");
            }
            
            System.out.println("Tambah menu lain? (y/n) : ");
            String jawaban = input.nextLine();
            
            if(jawaban.equalsIgnoreCase("n")){
                choose = false;
            }
        }
        
        System.out.println("Nama : ");
        String nama = input.nextLine();
        orderanBaru.setNama(nama);
        
        System.out.println("Nomor Meja : ");
        String meja = input.nextLine();
        orderanBaru.setMeja(meja);
        
        int totalBiaya = orderanBaru.totalBayar(); 
        
    }
   
    
}
