/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Adellia290426;

/**
 *
 * @author USER
 */
public class datapegawai {

    pegawai[] data = new pegawai[5];

    public void insert(pegawai pegawai, int index) {
        if (index >= 0 && index < data.length) {
            data[index] = pegawai;
        } else {
            System.out.println("Index tidak valid!");
        }
    }

    public void update(pegawai pegawaiBaru, int index) {
        if (index >= 0 && index < data.length && data[index] != null) {
            data[index] = pegawaiBaru;
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    public void delete(int index) {
        if (index >= 0 && index < data.length && data[index] != null) {
            data[index] = null;
        } else {
            System.out.println("Data tidak ditemukan!");
        }
    }

    public void view() {
        for (int i = 0; i < data.length; i++) {
            if (data[i] != null) {
                System.out.println("Data ke --> " + (i + 1));
                System.out.println("NIP         : " + data[i].getNip());
                System.out.println("Nama        : " + data[i].getNama());
                System.out.println("Golongan    : " + data[i].getGolongan());
                System.out.println("Gaji Pokok  : " + data[i].getGajiPokok());
                System.out.println("Tunjangan   : " + data[i].getTunjangan());
                System.out.println("Potongan    : " + data[i].getPotongan());
                System.out.println("Gaji Bersih : " + data[i].getGajiBersih());
                System.out.println("-----------------------------");
            }
        }
    }
}

