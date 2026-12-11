package cat.escolapia;

// Fil que suma un tram concret d'un array (des de posInici fins a posFinal, sense incloure)
public class CalculFil extends Thread {

    private int[] array;
    private int posInici;
    private int posFinal;
    private int resultat;

    // Rebem l'array sencer i el tram (posInici, posFinal) que li toca a aquest fil
    public CalculFil(int[] array, int posInici, int posFinal) {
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

        resultat = suma;
    }

    // Getter perque la classe Main pugui llegir la suma parcial un cop el fil ha acabat
    public int getResultat() {
        return resultat;
    }
}
