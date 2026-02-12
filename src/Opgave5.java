/* Hvis du kører programmet får du en række fejl.
 * Fix programmet så det kan køre
 * outputtet bliver:
 * "7 is the smallest!"
 *
 *  OBS! Skriv hvad du har gjort som kommentar ud for hver linje du fixer
 */


void main() {

	int a = 7, b = 42;

	int smaller = minimum(a,b); // Gemt outputtet fra minimum(a,b) i en variabel smaller

	if (smaller == a) { //Rettet {} til ()

		System.out.println(a + " is the smallest!"); // Flyttet a ud af strengen

	}

}

int minimum(int a, int b) { // Rettet void til int

	int smaller = a; // Initialiseret smaller før if-betingelsen

	if (a < b) {

		smaller = a; // Slettet int

	} else if (a >= b) { // Rettet else til else if

		smaller = b; // Slettet int

	}

	return smaller; // Slettet int

}