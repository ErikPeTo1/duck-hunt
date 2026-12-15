# Duck Hunt · Fase 4: bucle de joc + moure J

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la meva fase, la 4 (Andrés / Pistacho). Issue: #5.

Executar: `java DuckHunt.java`

## Què he fet

He fet el bucle principal del joc. A cada torn passen tres coses:

1. Es dibuixa el tauler (el codi de dibuixar és de l'Erik, fase 3; jo només l'he posat dins del bucle).
2. Es llegeix una tecla.
3. La J es mou una casella amb W, A, S o D.

El bucle és un `while (!acabat)`. De moment no hi ha manera de guanyar ni perdre (això és la fase 7), així que per sortir cal fer Ctrl+C o Ctrl+D.

## Com ho he fet

- Llegeixo la tecla amb `llegir.next()` i em quedo amb la primera lletra amb `charAt(0)`. La passo a minúscula amb `Character.toLowerCase`, així `W` i `w` fan el mateix.
- Cada tecla canvia una coordenada de la J:

| Tecla | Moviment | Codi |
|---|---|---|
| W | amunt | `jy--` |
| S | avall | `jy++` |
| A | esquerra | `jx--` |
| D | dreta | `jx++` |

- Abans de moure comprovo que no surti del tauler (`jy > 0`, `jy < alt - 1`, `jx > 0`, `jx < ample - 1`). Si és a la vora, no es mou i surt un avís.
- Si la tecla no és W, A, S ni D, surt "Només W, A, S o D.".
- He tret els `println` de prova de la fase 2, perquè ara ja es veu el tauler.
- Al codi he marcat amb comentaris quina part és meva i quina és de l'Erik.

## Complicacions

**Tenir clares les tecles i el moviment.** El que més em va costar va ser tenir al cap quina tecla fa cada moviment i passar-ho a codi: saber quina coordenada canvia (la x o la y) i si suma o resta. Per això m'he fet la taula de dalt.

## Proves

- Tauler de 20x10, prement `a` moltes vegades i després `w` moltes vegades: la J arriba a la cantonada (0, 0) i no se'n surt; a cada intent de passar la vora surt l'avís.
- Una tecla que no toca (`x`): surt "Només W, A, S o D." i la J no es mou.
- `D` en majúscula: la J es mou a la dreta igual que amb `d`.

## Fonts que vaig fer servir

Exercicis de classe de M03, del meu repositori [DAM-java](https://github.com/TehmKench/DAM-java):

- [EJ34](https://github.com/TehmKench/DAM-java/blob/main/03-Switch/EJ34.java): llegir una lletra amb `sc.next().toLowerCase().charAt(0)`, el mateix que faig per llegir la tecla.
- [EJ59](https://github.com/TehmKench/DAM-java/blob/main/07-Combinados/EJ59.java): joc amb `Random` i un `while` que es repeteix fins que s'acaba la partida.
- [EJ74](https://github.com/TehmKench/DAM-java/blob/main/09-Array/EJ74.java): joc d'enfonsar vaixells, amb el bucle `while (!guanyat)` i un tauler de files i columnes.

Autors: Erik i Andrés.
