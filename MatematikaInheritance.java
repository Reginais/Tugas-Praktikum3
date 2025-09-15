package MatematikaInheritance;

// Memanggil Method dari Class Matematika2
import Matematika2.Matematika2;

public class MatematikaInheritance {
    public static void main(String[] args) {
        Matematika2 m2 = new Matematika2();
        
        // Memanggil kembali Method dari Class Matematika
        System.out.println("Pertambahan : 20 + 10 = " + m2.pertambahan(20, 10));
        System.out.println("Pengurangan : 10 - 5 = " + m2.pengurangan(10, 5));
        System.out.println("Perkalian : 10 * 3 = " + m2.perkalian(10, 3));
        System.out.println("Pembagian : 20 / 2 = " + m2.pembagian(20, 2));
        
        // Memanggil kembali Method dari Class Matematika2
        System.out.println("Modulus : 20 % 3 = " + m2.modulus(20, 3));
    }
    
}
