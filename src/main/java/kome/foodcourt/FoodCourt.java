/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package kome.foodcourt;

/**
 *
 * @author inah
 */

import java.util.Scanner;

public class FoodCourt {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        while(true){
            System.out.println("======== Gadjah Mada Food Court =========");
            System.out.println("Selamat Datang di Gadjah Mada Food Court");
            System.out.println("Silahkan Pilih : ");
            System.out.println("1. Tampilkan Menu ");
            System.out.println("2. Antrean Saat Ini ");
            System.out.println("3. Keluar ");
            System.out.println("\n Masukkan Pilihan (1-3) : ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            if(pilihan == 3){
                System.out.println("Terima Kasih Telah Berkunjung ... ");
                System.out.println("Datang Lagi Yahh ^^");
                System.out.println(" =====================================");
                break;
            }
            
            switch(pilihan){
                case 1 : 
                    System.out.println("====== Main Menu ======");
                    for(int i = 0; i < 5; i++){
                        System.out.println("[" + (i+1) + "]");
                        katalog[i].cetakMenu();
                    }
                    System.out.println("============================");
                    System.out.println("");
                    System.out.println("1) Buat Order 2) Kembali");
                    int action = input.nextInt();
                    input.nextLine();
                    
                    if(action == 2){
                        break;
                    }
                    
                    System.out.println("Pilihan (1-5) : ");
                    int order = input.nextInt();
                    input.nextLine();
                    
            }
        }
        
    }
}
