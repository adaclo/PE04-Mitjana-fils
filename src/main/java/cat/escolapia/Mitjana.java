package cat.escolapia;

public class Mitjana extends Thread {

    private int[] array;
    private int posInici;
    private int posFinal;
    private double resultat;

    public Mitjana(int[] array, int posInici, int posFinal) {
        this.array = array;
        this.posInici = posInici;
        this.posFinal = posFinal;
    }

    @Override
    public void run() {
        int suma = 0;

        // Sumem nomes el tram d'array que li toca a aquest fil
        for (int i = posInici; i < posFinal; i++) {
            suma += array[i];
        }

        resultat = (double) suma / (posFinal - posInici);
    }

    public double getResultat() {
        return resultat;
    }
}
