public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();

        System.out.println("=== Mezclar el Deck ===");
        deck.shuffle();

        System.out.println("\n=== Primera carta (head) ===");
        deck.head();

        System.out.println("\n=== Carta al azar (pick) ===");
        deck.pick();

        System.out.println("\n=== Mano de 5 cartas (hand) ===");
        deck.hand();
    }
}
