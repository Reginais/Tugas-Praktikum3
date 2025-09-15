package KonversiSuhu1;

// Memanggil Method dari Class KonversiSuhu
import KonversiSuhu.KonversiSuhu;

public class KonversiSuhu1 extends KonversiSuhu {
    
    // Menambahkan Method fahrenheitToReamur
    public double fahrenheitToReamur(double f) {
        return (f - 32) * 4/9;
    }
}
