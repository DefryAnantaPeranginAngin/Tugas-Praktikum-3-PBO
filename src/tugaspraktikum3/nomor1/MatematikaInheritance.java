package tugaspraktikum3.nomor1;

/**
 *
 * @author Defry Ananta
 */

public class MatematikaInheritance {
    public static void main(String[] args) {
        // pakai objek dari Matematika2 (yang sudah ditambahkan method modulus)
        Matematika2 m = new Matematika2();

        // method dari Matematika (terwarisi)
        System.out.println("Pertambahan : " + m.pertambahan(20, 10));
        System.out.println("Pengurangan : " + m.pengurangan(10, 5));
        System.out.println("Perkalian   : " + m.perkalian(10, 3));
        System.out.println("Pembagian   : " + m.pembagian(21, 2));
        System.out.println("Modulus     : " + m.modulus(21, 2)); // method dari Matematika2
    }
}