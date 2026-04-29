/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Adellia290426;

/**
 *
 * @author USER
 */
public class pegawai {
    private String nip;
    private String nama;
    private String golongan;
    private double gajiPokok;
    private double tunjangan;
    private double potongan;
    private double gajiBersih;
    
    public pegawai(String nip, String nama, String golongan){
        this.nip = nip;
        this.nama = nama;
        this.golongan = golongan;
        hitungGaji();
    }
    
    private void hitungGaji() {
        if (golongan.equalsIgnoreCase("3a")) {
            gajiPokok = 2000000;
        } else if (golongan.equalsIgnoreCase("3b")) {
            gajiPokok = 2500000;
        } else if (golongan.equalsIgnoreCase("3c")) {
            gajiPokok = 3000000;
        } else {
            gajiPokok = 0;
        }
        
        tunjangan = 0.1 * gajiPokok;
        potongan = 0.02 * gajiPokok;
        gajiBersih = gajiPokok+tunjangan-potongan;
    }
    
    public String getNip(){return nip;}
    public String getNama(){return nama;}
    public String getGolongan(){return golongan;}
    public double getGajiPokok(){return gajiPokok;}
    public double getTunjangan(){return tunjangan;}
    public double getPotongan(){return potongan;}
    public double getGajiBersih(){return gajiBersih;}
}
