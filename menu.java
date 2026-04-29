/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Adellia290426;

/**
 *
 * @author USER
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class menu {
    public static void main(String[] args) throws IOException {

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        datapegawai data = new datapegawai();

        int pilihan;

        do {
            System.out.println("\n===== MENU PEGAWAI =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Lihat Data");
            System.out.println("3. Update Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih: ");
            pilihan = Integer.parseInt(input.readLine());

            if (pilihan == 1) {

                System.out.print("Index (0-4): ");
                int index = Integer.parseInt(input.readLine());

                System.out.print("NIP: ");
                String nip = input.readLine();

                System.out.print("Nama: ");
                String nama = input.readLine();

                System.out.print("Golongan (3a/3b/3c): ");
                String gol = input.readLine();

                pegawai p = new pegawai(nip, nama, gol);
                data.insert(p, index);

            } else if (pilihan == 2) {
                data.view();

            } else if (pilihan == 3) {

                System.out.print("Index yang diupdate (0-4): ");
                int index = Integer.parseInt(input.readLine());

                System.out.print("NIP baru: ");
                String nip = input.readLine();

                System.out.print("Nama baru: ");
                String nama = input.readLine();

                System.out.print("Golongan baru: ");
                String gol = input.readLine();

                pegawai p = new pegawai(nip, nama, gol);
                data.update(p, index);

            } else if (pilihan == 4) {
                System.out.print("Index yang dihapus (0-4): ");
                int index = Integer.parseInt(input.readLine());

                data.delete(index);
            }

        } while (pilihan != 5);

        System.out.println("Program selesai.");
    }
}