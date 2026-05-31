# Deck de Poker - Proyecto Java

## Reporte de la Solución

### ¿Cómo funciona la baraja de poker?

Una baraja estándar de poker consta de **52 cartas** divididas en 4 palos:

| Palo       | Color  |
|------------|--------|
| Corazones  | Rojo   |
| Diamantes  | Rojo   |
| Tréboles   | Negro  |
| Picas      | Negro  |

Cada palo contiene 13 cartas con los siguientes valores: **A, 2, 3, 4, 5, 6, 7, 8, 9, 10, J, Q, K**.

- **A (As):** Puede valer 1 u 11 dependiendo del juego.
- **J (Jota), Q (Reina), K (Rey):** Son las figuras, generalmente valen 10.
- **2–10:** Valen su número correspondiente.

---

### Funcionamiento del Programa

El programa simula una baraja de poker mediante dos clases principales:

#### Clase `Card`
Representa una carta individual con tres atributos:
- `palo` — El palo de la carta (Corazones, Diamantes, Tréboles, Picas).
- `color` — El color correspondiente al palo (Rojo o Negro).
- `valor` — El valor de la carta (A, 2-10, J, Q, K).

#### Clase `Deck`
Representa el mazo completo de 52 cartas. Utiliza dos estructuras del **Collection Framework** de Java:
- `LinkedList<Card>` — Almacena las cartas activas del deck, permitiendo inserción y eliminación eficiente.
- `ArrayList<Card>` — Almacena una copia de referencia de las 52 cartas originales.

El deck se inicializa automáticamente con las 52 combinaciones posibles (4 palos × 13 valores).

#### Métodos implementados:

| Método    | Descripción |
|-----------|-------------|
| `shuffle()` | Mezcla aleatoriamente las cartas del deck usando `Collections.shuffle()`. |
| `head()`    | Extrae y muestra la primera carta del deck. |
| `pick()`    | Extrae y muestra una carta al azar del deck. |
| `hand()`    | Extrae y muestra 5 cartas al azar, simulando una mano de poker. |

Cada método que extrae cartas las **remueve** del deck, reduciendo el total disponible, e imprime cuántas cartas quedan.

#### Clase `Main`
Contiene el método `main` que demuestra el uso del programa ejecutando cada método del deck en secuencia.

---

### Cómo compilar y ejecutar

```bash
cd src
javac Card.java Deck.java Main.java
java Main
```

### Ejemplo de salida

```
=== Mezclar el Deck ===
Se mezcló el Deck.

=== Primera carta (head) ===
Picas,Negro,7
Quedan 51

=== Carta al azar (pick) ===
Corazones,Rojo,A
Quedan 50

=== Mano de 5 cartas (hand) ===
Diamantes,Rojo,3
Tréboles,Negro,K
Corazones,Rojo,9
Picas,Negro,J
Diamantes,Rojo,6
Quedan 45
```

---

### Repositorio

Liga al repositorio: `https://github.com/TU_USUARIO/clase1`

*(Reemplaza con tu enlace real una vez subido.)*
