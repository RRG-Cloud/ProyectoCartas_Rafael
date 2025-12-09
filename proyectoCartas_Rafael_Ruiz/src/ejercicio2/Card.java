package ejercicio2;

/**
 * Representa un palo y un valor
 */
public class Card {

	/** Es el palo de la carta, por ejemplo Spades o Heart*/
	public String suit;
	
	/**Es el valor de la carta, por ejemplo 4 o 5*/
	public String value;
	
	/**
	 * Construye una carta asignándole un palo y un valor.
	 * @param suit es el palo de la carta
	 * @param value es el valor de la carta
	 */
	public Card (String suit, String value) {
		this.suit = suit;
		this.value = value;
	}
	
	/**
	 * Devuelve una representación en texto de la carta en formato "palo-valor".
	 */
	public String toString () {
		return (this.suit+"-"+this.value);
	}
}