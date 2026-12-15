# Duck Hunt · Fase 3: dibuixar el tauler

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la fase 3 (Erik). Issue: #4.

Executar: `java DuckHunt.java`

## Què fa

Dibuixa el tauler per pantalla: un `.` a cada casella buida i la lletra de la figura (J, D, G o X) a la seva posició.

## Com està fet

- Dos `for` niats: el de fora recorre les files (`y` de 0 a `alt - 1`) i el de dins les columnes (`x` de 0 a `ample - 1`).
- Dins de cada casella, una cadena de `if / else if / else` mira si coincideix amb J, D, G o X; si no és cap, escriu `.`.
- `print` dins del bucle de columnes (tot a la mateixa línia) i `println()` en acabar cada fila.
- La J no es dibuixa si `rescatat` és `true`: quan el jugador rescata el pollet, desapareix i es passa a controlar la D (fase 6).
- A la fase 4 aquest bloc ha d'anar dins del bucle de joc perquè es torni a dibuixar a cada torn.

## Proves

Amb un tauler de 20x10 i les posicions a l'atzar de la fase 2 (per exemple J (15,2), D (9,2), G (19,9), X (5,7)), cada lletra surt a la columna i fila que toca i el tauler té 10 línies de 20 caràcters.

## Complicacions

*(Pendent: ho escriu l'Erik amb les seves paraules.)*

## Fonts

- Enunciat del projecte (M03, Programació).
- *(Pendent: apunts o webs que s'hagin fet servir de veritat.)*

Autors: Erik i Andrés.
