package cat.escolapia;

import java.util.Random;

public class Main {

    public static final int MIDA_ARRAY = 10000;

    public static void main(String[] args) {
        int[] numeros = new int[MIDA_ARRAY];
        Random random = new Random();

        // Omplim l'array amb nombres random de l'1 al 10
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(10) + 1;
        }

        System.out.println("Array de " + numeros.length + " posicions generat.");
    }
}
