package tugaspraktikum3.nomor2;

/**
 *
 * @author Defry Ananta
 */

public class DemoKonversiSuhu {
    public static void main(String[] args) {
        // Buat objek dari KonversiSuhu2 
        KonversiSuhu2 ks = new KonversiSuhu2();

        double c = 100;   // contoh suhu Celcius
        double f = 212;   // contoh suhu Fahrenheit

        // Memanggil method dari KonversiSuhu
        System.out.println(c + " derajat C = " + ks.celciusToFahrenheit(c) + " derajat F");
        System.out.println(c + " derajat C = " + ks.celciusToReamur(c) + " derajat Re");
        System.out.println(f + " derajat F = " + ks.fahrenheitToReamur(f) + " derajat Re"); // Memanggil method dari KonversiSuhu2
    }
}