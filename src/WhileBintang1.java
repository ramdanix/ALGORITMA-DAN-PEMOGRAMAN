/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RAHMAT
 */
public class WhileBintang1 {
    public static void main(String[] args) {
        int baris = 1;
        while (baris <= 5) {
            int kolom = 1;
            while (kolom <= baris) {
                System.out.print("* ");
                kolom++;
            }
            System.out.println();
            baris++;
        }
    }
}
