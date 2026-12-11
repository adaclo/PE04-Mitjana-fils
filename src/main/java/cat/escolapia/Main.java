package cat.escolapia;

import java.util.Random;

public class Main {

    public static final int MIDA_ARRAY = 10000;
    public static final int NUM_FILS = 5;

    public static void main(String[] args) throws InterruptedException {
        int[] numeros = new int[MIDA_ARRAY];
        Random random = new Random();

        // Omplim l'array amb nombres random de l'1 al 10
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(10) + 1;
        }

        System.out.println("Array de " + numeros.length + " posicions generat.");

        int tramPerFil = MIDA_ARRAY / NUM_FILS;
        CalculFil[] fils = new CalculFil[NUM_FILS];

        // Creem i llancem els 5 fils, cadascun amb el seu tram de l'array
        for (int i = 0; i < NUM_FILS; i++) {
            int posInici = i * tramPerFil;
            int posFinal = posInici + tramPerFil;
            fils[i] = new CalculFil(numeros, posInici, posFinal);
            fils[i].start();
        }

        // Esperem que tots els fils hagin acabat i sumem els seus resultats parcials
        int sumaParcials = 0;
        for (int i = 0; i < NUM_FILS; i++) {
            fils[i].join();
            System.out.println("Fil " + i + " -> suma parcial: " + fils[i].getResultat());
            sumaParcials += fils[i].getResultat();
        }

        double mitjaMultifil = (double) sumaParcials / MIDA_ARRAY;
        System.out.println("Mitja total (multifil): " + mitjaMultifil);

        // Calculem la mitja al fil principal, sense fils, per comprovar el resultat
        int sumaTotal = 0;
        for (int i = 0; i < numeros.length; i++) {
            sumaTotal += numeros[i];
        }
        double mitjaSeqencial = (double) sumaTotal / numeros.length;

        System.out.println("Mitja total (fil principal): " + mitjaSeqencial);

        if (mitjaMultifil == mitjaSeqencial) {
            System.out.println("Les dues mitjes coincideixen!");
        } else {
            System.out.println("Les dues mitjes NO coincideixen.");
        }
    }
}
