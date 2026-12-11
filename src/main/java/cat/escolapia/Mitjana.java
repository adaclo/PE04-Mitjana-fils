package cat.escolapia;

// Fil que calcula la mitja d'un tram concret d'un array (des de posInici fins a posFinal, sense incloure)
public class Mitjana extends Thread {

    private int[] array;
    private int posInici;
    private int posFinal;
    private double resultat;

    // Rebem l'array sencer i el tram (posInici, posFinal) que li toca a aquest fil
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

    // Getter perque la classe Main pugui llegir la mitja un cop el fil ha acabat
    public double getResultat() {
        return resultat;
    }
}
