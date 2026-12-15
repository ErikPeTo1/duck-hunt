# Duck Hunt · Fase 7: guanyar / perdre

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la fase 7 (Erik). Issue: #8. Surt de `fase-5`.

Executar: `java DuckHunt.java`

## Què fa

Comprova si la partida s'ha acabat:

- **Guanyes** si el pollet ja està rescatat i arriba a la sortida (X).
- **Perds** si la guineu és a la mateixa casella que el pollet, tant si l'ha atrapat ella com si el jugador l'hi ha portat a sobre.

En els dos casos escriu el missatge i posa `acabat = true` perquè el bucle de joc s'aturi.

## Com està fet

- Un `if / else if`: primer mira la victòria (`rescatat && dx == sx && dy == sy`) i després la derrota (`gx == dx && gy == dy`).
- Cal `rescatat` a la condició de victòria: si no, un pollet sense rescatar que estigués a la X donaria la partida per guanyada.
- Dins del bucle de la fase 4 s'ha de comprovar **dues vegades**: després del moviment del jugador (pot portar D a la X, o a sobre de G) i després del moviment de la guineu (pot atrapar D). Si després del jugador ja s'ha acabat, la guineu no s'ha de moure.

## Proves

Es van provar les condicions a part amb posicions fixes:

| Cas | Resultat |
|---|---|
| D rescatat a la X | guanya |
| D sense rescatar a la X | segueix |
| G sobre D | perd |
| G sobre D, ja rescatat | perd |
| Cap de les anteriors | segueix |

## Complicacions

*(Pendent: ho escriu l'Erik amb les seves paraules.)*

## Fonts

- Enunciat del projecte (M03, Programació).
- *(Pendent: apunts o webs que s'hagin fet servir de veritat.)*

Autors: Erik i Andrés.
