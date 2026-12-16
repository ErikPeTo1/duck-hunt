# Duck Hunt · Fase 6: rescat del pollet

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la meva fase, la 6 (Andrés / Pistacho). Issue: #7. Surt de `fase-4`.

Executar: `java DuckHunt.java`

## Què he fet

Quan la J arriba a la casella del pollet:

1. `rescatat` passa a `true` i surt el missatge "Has rescatat el pollet! Ara porta'l a la sortida (X)."
2. La J desapareix del tauler.
3. A partir d'aquí, amb W, A, S i D es mou la D.

## Com ho he fet

- Després de moure la J, comprovo si ha caigut a sobre de la D: `!rescatat && jx == dx && jy == dy`.
- Per fer que WASD mogui la D no he tocat el codi de moure de la fase 4: la J es continua movent igual, però si ja està rescatat la D copia la posició de la J (`dx = jx; dy = jy;`). Així el jugador "arrossega" el pollet i les vores del tauler ja funcionen soles.
- Que la J desaparegui ja ho fa el dibuix: només pinta la J si `!rescatat`.

## Complicacions

**El plantejament.** El que més em va costar va ser pensar com fer-ho abans de posar-me a programar: com fer que, un cop rescatat, les tecles moguessin la D en lloc de la J.

**Les condicions dels `if`.** De vegades tenia clar que calia un `if`, però no sabia quina condició havia de posar-hi.

## Proves

- Partides de 20x10 portant la J cap a la D: quan hi arriba surt el missatge, la J ja no es veu i les tecles mouen la D.
- Amb el pollet rescatat, anar contra la vora: la D no surt del tauler i surt l'avís.

Autors: Erik i Andrés.
