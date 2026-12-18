/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author RAHMAT
 */
public class Bangunruang {
    // Method dasar (akan di-override oleh subclass)
    public double hitungVolume() {
        return 0;
    }

    // Overloading 1: Menghitung volume kubus (1 parameter)
    public double hitungVolume(double sisi) {
        return sisi * sisi * sisi;
    }

    // Overloading 2: Menghitung volume balok (3 parameter)
    public double hitungVolume(double panjang, double lebar, double tinggi) {
        return panjang * lebar * tinggi;
    }
}