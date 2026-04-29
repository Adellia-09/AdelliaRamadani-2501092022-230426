/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Adellia290426;

/**
 *
 * @author USER
 */
public class pegawaiexamplle {
    public static void main(String[] args) {

        datapegawai data = new datapegawai();

        pegawai p1 = new pegawai("001", "Adellia", "3a");
        data.insert(p1, 0);

        pegawai p2 = new pegawai("002", "Budi", "3b");
        data.insert(p2, 1);

        data.view();
    }
}
