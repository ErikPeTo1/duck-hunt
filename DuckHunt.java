import java.util.Scanner;

public class DuckHunt {
/*Programareu el joc del Duck Hunter en parelles.
Primer de tot el jugador podrà escollir la mida del tauler de joc: la x entre 20 i  40 i la y entre 10 i 20.

A partir d'aquí el programa aleatòriament col·locarà les figures al tauler: el Jugador (J), el pollet (D),
la guineu (G) i la sortida (X)

Un cop estan posicionades les figures en el taulell es tracta que el jugador mitjançant les lletres WASD es desplaci cap a
salvar el pollet abans no hi arribi la guineu, per a cada moviment del jugador la màquina mourà la guineu apropant-se també
a caçar el pollet.

Si la guineu arriba abans que el Jugador, el Jugador ha perdut, si hi arriba abans el Jugador, aquest ha d'anar a la X per
sortir per guanyar, esquivant la guineu també.

Quan el pollet és salvat pel Jugador, la D és arrosegada pel Jugador per portar-la fins a la X.
*/
	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		// Variables acordades (x = columna, y = fila)
		int ample, alt;              // mida del tauler
		int jx = 0, jy = 0;          // jugador (J)
		int dx = 0, dy = 0;          // pollet (D)
		int gx = 0, gy = 0;          // guineu (G)
		int sx = 0, sy = 0;          // sortida (X)
		boolean rescatat = false;    // true quan J arriba a D
		boolean acabat = false;      // true quan la partida s'acaba

		// FASE 1: mida del tauler
		do {
			System.out.println("Ample del tauler (20-40):");
			while (!llegir.hasNextInt()) {   // si no és un número, el descartem i tornem a demanar
				llegir.next();
				System.out.println("Això no és un número. Ample del tauler (20-40):");
			}
			ample = llegir.nextInt();
		} while (ample < 20 || ample > 40);

		do {
			System.out.println("Alt del tauler (10-20):");
			while (!llegir.hasNextInt()) {
				llegir.next();
				System.out.println("Això no és un número. Alt del tauler (10-20):");
			}
			alt = llegir.nextInt();
		} while (alt < 10 || alt > 20);

		// FASE 2: col·locar figures (Pistacho)

		// FASE 3: dibuixar el tauler (Erik)

		llegir.close();
	}
}
