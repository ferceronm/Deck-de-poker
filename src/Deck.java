import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;

public class Deck {
    private LinkedList<Card> cartas;
    private ArrayList<Card> cartasOriginales;

    public Deck() {
        cartas = new LinkedList<>();
        cartasOriginales = new ArrayList<>();
        inicializarDeck();
    }

    private void inicializarDeck() {
        String[] palos = {"Corazones", "Diamantes", "Tréboles", "Picas"};
        String[] colores = {"Rojo", "Rojo", "Negro", "Negro"};
        String[] valores = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        for (int i = 0; i < palos.length; i++) {
            for (String valor : valores) {
                Card carta = new Card(palos[i], colores[i], valor);
                cartas.add(carta);
                cartasOriginales.add(carta);
            }
        }
    }

    public void shuffle() {
        Collections.shuffle(cartas);
        System.out.println("Se mezcló el Deck.");
    }

    public Card head() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        Card carta = cartas.removeFirst();
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size());
        return carta;
    }

    public Card pick() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return null;
        }
        Random random = new Random();
        int index = random.nextInt(cartas.size());
        Card carta = cartas.remove(index);
        System.out.println(carta);
        System.out.println("Quedan " + cartas.size());
        return carta;
    }

    public Card[] hand() {
        if (cartas.size() < 5) {
            System.out.println("No hay suficientes cartas en el deck.");
            return null;
        }
        Card[] mano = new Card[5];
        Random random = new Random();
        for (int i = 0; i < 5; i++) {
            int index = random.nextInt(cartas.size());
            mano[i] = cartas.remove(index);
            System.out.println(mano[i]);
        }
        System.out.println("Quedan " + cartas.size());
        return mano;
    }
}
