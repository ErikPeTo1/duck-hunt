# Duck Hunt · Fase 5: moure la guineu

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la fase 5 (Erik). Issue: #6.

Executar: `java DuckHunt.java`

## Què fa

A cada torn, la guineu (G) s'apropa una casella cap al pollet (D). No pot trepitjar mai el jugador (J): si el té al davant, l'envolta.

## Com està fet

- `pasX` i `pasY` valen -1, 0 o 1 segons cap on queda la D respecte de la G.
- `primerX`: la G es mou primer per l'eix on és més lluny de la D (`Math.abs(dx - gx) >= Math.abs(dy - gy)`).
- Si aquest pas cau sobre J (i encara no s'ha rescatat el pollet), prova l'altre eix.
- Si J és just al mig, a la mateixa fila o columna, l'altre pas valdria 0 i la G es quedaria bloquejada per sempre (n'hi hauria prou de posar-se davant per guanyar). Per evitar-ho, la G fa un pas cap a un costat (+1, o -1 si és a la vora del tauler).
- A la fase 4 aquest bloc ha d'anar dins del bucle de joc, just després del moviment del jugador.

## Proves

Es va provar la lògica a part amb posicions fixes i 15 torns seguits. En tots els casos la G arriba a la D, no trepitja mai la J i no surt del tauler:

| Cas | Resultat |
|---|---|
| D en diagonal | arriba alternant eixos |
| J al mig de la mateixa fila | l'envolta per sota i arriba |
| J al mig, a la vora de baix | l'envolta per dalt i arriba |
| J al mig de la mateixa columna | l'envolta pel costat i arriba |
| J al mig, a la vora dreta | l'envolta per l'esquerra i arriba |

## Complicacions

*(Pendent: ho escriu l'Erik amb les seves paraules.)*

## Fonts

- Enunciat del projecte (M03, Programació).
- *(Pendent: apunts o webs que s'hagin fet servir de veritat.)*

Autors: Erik i Andrés.
