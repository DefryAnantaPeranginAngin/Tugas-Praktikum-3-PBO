package tugaspraktikum3.nomor2;

/**
 *
 * @author Defry Ananta
 */

public class KonversiSuhu2 extends KonversiSuhu {
    // Method konversi dari Fahrenheit ke Reamur
    double fahrenheitToReamur(double f) {
        return (f - 32) * 4 / 9;
    }
}