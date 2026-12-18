package pertemuan9;

public class ForBintang1 {
    public static void main(String[] args) {
        for (int baris = 1; baris <= 5; baris++) {
            for (int kolom = 1; kolom <= baris; kolom++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
