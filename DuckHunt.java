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
		int moviments = 0;           // FASE 8: moviments fets pel jugador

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

		// ==================================================================
		// FASE 2 · Pistacho · Col·locar figures a l'atzar
		// Cada figura surt en una casella lliure: si coincideix, es torna a tirar.
		// ==================================================================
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
		// ======================== fi FASE 2 · Pistacho ====================

		// ==================================================================
		// FASE 4 · Pistacho · Bucle de joc + moure J
		// Cada torn: 1) dibuixar  2) llegir la tecla  3) moure J
		//            4) comprovar final  5) moure G  6) tornar a comprovar
		// Els passos 4, 5 i 6 són de l'Erik (fases 5 i 7).
		// ==================================================================
		while (!acabat) {

			// 1) Dibuixar el tauler -> codi de l'ERIK (FASE 3), sense canvis
			// ------------------------------------------------------------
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
			// ------------------- fi codi de l'ERIK ---------------------

			int abansX = jx, abansY = jy;   // FASE 8: per saber si J s'ha mogut de veritat

			// 2) Llegir la tecla
			System.out.println("Moviment (W A S D):");
			if (!llegir.hasNext()) {   // si s'acaba l'entrada (Ctrl+D), sortim
				acabat = true;
			} else {
				char tecla = Character.toLowerCase(llegir.next().charAt(0));   // 'W' i 'w' valen igual

				// 3) Moure J una casella, sense sortir del tauler
				if (tecla == 'w' && jy > 0) {
					jy--;
				} else if (tecla == 's' && jy < alt - 1) {
					jy++;
				} else if (tecla == 'a' && jx > 0) {
					jx--;
				} else if (tecla == 'd' && jx < ample - 1) {
					jx++;
				} else if (tecla != 'w' && tecla != 'a' && tecla != 's' && tecla != 'd') {
					System.out.println("Només W, A, S o D.");
				} else {
					System.out.println("Per aquí no pots, és la vora del tauler.");
				}
			}

			// FASE 8 · Pistacho · només compta si J ha canviat de casella (no les vores ni les tecles dolentes)
			if (jx != abansX || jy != abansY) {
				moviments++;
			}

			// ==================================================================
			// FASE 6 · Pistacho · Rescat del pollet
			// Quan J arriba a D, J desapareix (ja no es dibuixa) i a partir
			// d'aquí WASD mou D: J i D van junts, així que D copia la posició de J.
			// ==================================================================
			if (!rescatat && jx == dx && jy == dy) {
				rescatat = true;
				System.out.println("Has rescatat el pollet! Ara porta'l a la sortida (X).");
			} else if (rescatat) {
				dx = jx;
				dy = jy;
			}
			// ======================== fi FASE 6 · Pistacho ====================

			// 4) Comprovar guanyar / perdre després del moviment de J
			// FASE 7: guanyar / perdre (Erik)
			if (rescatat && dx == sx && dy == sy) {
				System.out.println("Has portat el pollet a la sortida. HAS GUANYAT!");
				acabat = true;
			} else if (gx == dx && gy == dy) {   // també si el jugador porta D a sobre de G
				System.out.println("La guineu ha caçat el pollet. Has perdut...");
				acabat = true;
			}

			// Si J ja ha guanyat (o ha portat D a sobre de G), la guineu no es mou
			if (!acabat) {
				// 5) Moure la guineu
				// FASE 5: moure la guineu (Erik)
				int pasX = 0, pasY = 0;                  // cap on ha d'anar G: -1, 0 o 1
				if (dx > gx) pasX = 1; else if (dx < gx) pasX = -1;
				if (dy > gy) pasY = 1; else if (dy < gy) pasY = -1;

				boolean primerX = Math.abs(dx - gx) >= Math.abs(dy - gy);   // primer l'eix on és més lluny
				int nx = gx, ny = gy;
				if (primerX) nx += pasX; else ny += pasY;

				if (!rescatat && nx == jx && ny == jy) {   // no pot trepitjar J: prova l'altre eix
					nx = gx;
					ny = gy;
					if (primerX) {
						if (pasY == 0) pasY = (gy + 1 < alt) ? 1 : -1;   // J just al mig: l'esquiva per un costat
						ny += pasY;
					} else {
						if (pasX == 0) pasX = (gx + 1 < ample) ? 1 : -1;
						nx += pasX;
					}
				}
				if (!(!rescatat && nx == jx && ny == jy)) {   // si encara cau sobre J, es queda quieta
					gx = nx;
					gy = ny;
				}

				// 6) Tornar a comprovar guanyar / perdre (G pot atrapar D)
				// FASE 7: guanyar / perdre (Erik)
				if (rescatat && dx == sx && dy == sy) {
					System.out.println("Has portat el pollet a la sortida. HAS GUANYAT!");
					acabat = true;
				} else if (gx == dx && gy == dy) {   // també si el jugador porta D a sobre de G
					System.out.println("La guineu ha caçat el pollet. Has perdut...");
					acabat = true;
				}
			}
		}
		// ======================== fi FASE 4 · Pistacho ====================

		// FASE 8 · Pistacho · mostrar el comptador en acabar la partida
		System.out.println("Has fet " + moviments + " moviments.");

		llegir.close();
	}
}
