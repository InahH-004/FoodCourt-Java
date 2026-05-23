/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kome.foodcourt;

/**
 *
 * @author inah
 */

public class Menu {
    String namaMenu;
    int harga;
    boolean ketersediaan;
    
    Menu(String nama, int harga, boolean sedia){
        this.namaMenu = nama;
        this.harga = harga;
        this.ketersediaan = sedia;
    }
    
    public String getNama(){
        return namaMenu;
    }
    
    public int getHarga(){
        return harga;
    }
    
    public boolean getSedia(){
        return ketersediaan;
    }
    
    public void cetakMenu(){
        System.out.println(getNama());
        System.out.println("Harga      : " + getHarga());
        
        if(getSedia()){
            System.out.println("Keterangan : Tersedia" );
        }else{
            System.out.println("Keterangan : Habis");
        }
        
        
        System.out.println("-------------------------------");
        
    }
    
}
