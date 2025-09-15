package DemoKonversiSuhu;

// Memanggil Method dari Class KonversiSuhu1
import KonversiSuhu1.KonversiSuhu1;

public class DemoKonversiSuhu {
    public static void main(String[] args) {
        KonversiSuhu1 ks = new KonversiSuhu1();
        double c = 22;   // contoh input
        double f = 77;   // contoh input

        // Memanggil kembali Method dari Class KonversiSuhu
        System.out.println(c + " Celcius ke Fahrenheit = " + ks.celciusToFahrenheit(c));
        System.out.println(c + " Celcius ke Reamur = " + ks.celciusToReamur(c));
        
        // Memanggil kembali Method dari Class KonversiSuhu1
        System.out.println(f + " Fahrenheit ke Reamur = " + ks.fahrenheitToReamur(f));
    }
}    

