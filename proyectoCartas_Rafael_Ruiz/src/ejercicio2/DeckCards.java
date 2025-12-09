package ejercicio2;

import java.util.ArrayList;

/**
 * Clase ejecutable que genera una baraja de 52 cartas, la mezcla
 * de manera simple e imprime cinco cartas aleatorias por consola.
 */
public class DeckCards {

	/**
	 * Método principal. Construye la baraja, la mezcla e imprime cinco cartas
	 */
	public static void main(String[] args) {

		//Lista de palos disponibles
		String[] suits = { "Spades", "Diamonds", "Club", "Heart" };
		
		//Lista de valores disponibles para las cartas
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" };

		//ArrayList que almacenará las 52 cartas generadas
		ArrayList<Card> deck = new ArrayList<Card>();

		//En este bucle se generan todas las combinaciones de palo y valor
		for (int i = 0; i < suits.length; i++) {
			for (int j = 0; j < values.length; j++) {
				Card card = new Card(suits[i], values[j]);
				deck.add(card); //Añadimos la carta al mazo
			}
		}

		//Mezcla simple del mazo utilizando intercambios aleatorios
		for (int i = 0; i < deck.size(); i++) {
			int j = (int) Math.floor(Math.random() * i); //Índice aleatorio
			
			Card tmp = deck.get(i); //Guardamos la carta actual
			deck.set(i, deck.get(j)); //Sustituimos por la carta aleatoria
			deck.set(j, tmp); //Colocamos la carta actual en la posición j
		}

		//Imprimimos las cinco primeras cartas del mazo ya mazclado
		for (int i = 0; i < 5; i++) {
			System.out.println(deck.get(i));
		}

	}

}