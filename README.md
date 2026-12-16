# Duck Hunt · Fase 8: comptador de moviments

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la meva fase, la 8 (Andrés / Pistacho). Issue: #9. Surt de `fase-6`.

Executar: `java DuckHunt.java`

## Què he fet

Un comptador de moviments del jugador. Suma 1 cada vegada que el jugador es mou i, quan s'acaba la partida, surt "Has fet N moviments.".

## Com ho he fet

- Una variable nova, `int moviments = 0;`, amb la resta de variables.
- Al començament de cada torn guardo on és la J (`abansX`, `abansY`). Després del moviment, si la J ha canviat de casella, `moviments++`.
- Així no compten les tecles que no són WASD ni els intents de sortir del tauler, i no he hagut de tocar el codi de moure de la fase 4.
- Amb el pollet rescatat també compta, perquè qui es mou continua sent la J (la D la segueix).
- El missatge es mostra just després del bucle `while (!acabat)`.

## Complicacions

**El plantejament.** El que més em va costar va ser pensar com fer-ho abans de posar-me a programar: on posar el comptador i quan s'ha de sumar un moviment.

**Les condicions dels `if`.** De vegades tenia clar que calia un `if`, però no sabia quina condició havia de posar-hi.

## Proves

- `d`, `d`, `x`, `w`: surt "Només W, A, S o D." una vegada i "Has fet 3 moviments.".
- 30 vegades `a` en un tauler de 20x10: els moviments més els avisos de vora sumen 30 (per exemple 11 moviments i 19 avisos).

Autors: Erik i Andrés.
