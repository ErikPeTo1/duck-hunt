# Duck Hunt · Fase 1: mida del tauler

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la fase 1 (Erik). Issue: #2.

Executar: `java DuckHunt.java`

## Què fa

Demana l'ample (20-40) i l'alt (10-20) del tauler i no deixa continuar fins que els dos valors són vàlids. També declara totes les variables que vam acordar a l'issue #1, perquè cada fase faci servir els mateixos noms.

## Com està fet

- Un `do ... while` per a cada mida: es repeteix mentre el valor estigui fora de rang (`ample < 20 || ample > 40`).
- Dins, un `while (!llegir.hasNextInt())` que descarta el que no sigui un número amb `llegir.next()` i torna a demanar-lo. Sense això, escriure lletres feia petar el programa amb `InputMismatchException`.
- Variables acordades: `ample`, `alt`, `jx`/`jy`, `dx`/`dy`, `gx`/`gy`, `sx`/`sy`, `rescatat`, `acabat` (x = columna, y = fila).

## Proves

- `50` a l'ample → el torna a demanar; `25` → l'accepta.
- `5` a l'alt → el torna a demanar; `12` → l'accepta.
- `hola` o `xx` → surt "Això no és un número" i el torna a demanar, sense petar.

## Complicacions

*(Pendent: ho escriu l'Erik amb les seves paraules.)*

## Fonts

- Enunciat del projecte (M03, Programació).
- *(Pendent: apunts o webs que s'hagin fet servir de veritat.)*

Autors: Erik i Andrés.
