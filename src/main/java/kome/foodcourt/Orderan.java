/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kome.foodcourt;

/**
 *
 * @author inah
 */
public class Orderan {
    String idOrder;
    int nomorMenu;
    String atasNama;
    double total;
    String nomorMeja;
    
//    Orderan(String id, String nama, double total, String meja){
//        this.idOrder = id;
//        this.atasNama = nama;
//        this.total = total;
//        this.nomorMeja = meja;
//    }
    public void setNama(String nama){ this.atasNama = nama;}
    public void setMeja(String meja){ this.nomorMeja = meja;}
    
    public String getId(){ return idOrder; }
    public int getMenu(){ return nomorMenu;}
    public String getNama(){ return atasNama;}
    public double getTotal(){ return total; }
    public String getMeja(){ return nomorMeja;}
    
    Menu[] listPesanan = new Menu[5];
    int jumlahItem = 0;
    
    public void tambahMenuKeStruk(Menu m){
        if(jumlahItem < listPesanan.length){
            listPesanan[jumlahItem] = m;
            jumlahItem++;
        }else{
            System.out.println("Maksimal Pesanan ! ");
        }
    }
    
    
    public int totalBayar(){
        int total = 0;
        for(int i = 0; i < jumlahItem; i++){
            total += listPesanan[i].getHarga();
        }
        
        return total;
    }
    
    
}
