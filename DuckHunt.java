import java.util.Random;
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

		// FASE 1: mida del tauler (Erikpeto)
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
		Random atzar = new Random();   // nextInt(n) dona 0..n-1

		jx = atzar.nextInt(ample);
		jy = atzar.nextInt(alt);

		do {   // el pollet no pot caure sobre el jugador
			dx = atzar.nextInt(ample);
			dy = atzar.nextInt(alt);
		} while (dx == jx && dy == jy);

		do {   // la guineu no pot caure sobre J ni D
			gx = atzar.nextInt(ample);
			gy = atzar.nextInt(alt);
		} while ((gx == jx && gy == jy) || (gx == dx && gy == dy));

		do {   // la sortida no pot caure sobre J, D ni G
			sx = atzar.nextInt(ample);
			sy = atzar.nextInt(alt);
		} while ((sx == jx && sy == jy) || (sx == dx && sy == dy) || (sx == gx && sy == gy));

		// Prova: coordenades de cada figura
		System.out.println("J: (" + jx + ", " + jy + ")");
		System.out.println("D: (" + dx + ", " + dy + ")");
		System.out.println("G: (" + gx + ", " + gy + ")");
		System.out.println("X: (" + sx + ", " + sy + ")");

		// FASE 3: dibuixar el tauler (Erik)
		// (a la fase 4 aquest bloc anirà dins del bucle de joc)
		for (int y = 0; y < alt; y++) {          // files
			for (int x = 0; x < ample; x++) {    // columnes
				if (!rescatat && x == jx && y == jy) {   // J desapareix quan rescata D
					System.out.print("J");
				} else if (x == dx && y == dy) {
					System.out.print("D");
				} else if (x == gx && y == gy) {
					System.out.print("G");
				} else if (x == sx && y == sy) {
					System.out.print("X");
				} else {
					System.out.print(".");
				}
			}
			System.out.println();
		}

		llegir.close();
	}
}
