# Duck Hunt · Fase 2: col·locar figures a l'atzar

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la fase 2, la que em tocava a mi (Andrés / Pistacho). Issue: #3.

Executar: `java DuckHunt.java`

## Què hem fet

Un cop l'Erik ja demanava la mida del tauler (fase 1), faltava posar-hi les quatre figures: J, D, G i X. Cada una surt en una casella a l'atzar i mai n'hi pot haver dues a la mateixa.

De moment el programa només escriu les coordenades de cada figura per comprovar que funciona. El tauler el dibuixa l'Erik a la fase 3.

## Com ho hem fet

- Un `Random atzar`, amb `nextInt(ample)` per a la x i `nextInt(alt)` per a la y.
- La J es posa directament, perquè encara no hi ha res al tauler.
- Les altres tres van dins d'un `do ... while`: es tria una casella i, si coincideix amb alguna figura que ja hi és, es torna a tirar.
- Cada figura només comprova les d'abans: D mira J, G mira J i D, X mira les tres.
- Fem servir les variables que vam acordar a l'issue #1 (`jx`, `jy`, `dx`, `dy`...), així l'Erik les pot fer servir directament quan dibuixa.

## Complicacions

**Figures a la mateixa casella.** Si només tires el `Random` quatre cops, dues figures poden caure al mateix lloc i després, al dibuixar el tauler, se'n perd una. Per això cada figura va dins d'un `do ... while` que repeteix fins que la casella està lliure.

**`nextInt` i els límits.** Dubtava entre `nextInt(ample)` i `nextInt(ample - 1)`. `nextInt(n)` dona de 0 a n-1, i com que el tauler va de 0 a `ample - 1`, amb `nextInt(ample)` ja n'hi ha prou. Amb `ample - 1` la última columna no sortiria mai, i si hi sumes 1 et surts del tauler.

**Git i les branques.** El primer cop vaig pujar la fase directament a `main` i, a més, se'm va esborrar el README sense adonar-me'n. Ara cada fase va a la seva branca (`fase-1`, `fase-2`, ...) i `main` es queda buit fins que tinguem el joc sencer i depurat.

## Proves

L'he executat unes quantes vegades amb el tauler de 20x10 (el més petit, on és més fàcil que coincideixin) i escrivint lletres i números fora de rang a la mida, per veure que la fase 1 ho continua demanant bé. Cada cop surten coordenades diferents i cap de repetida.

## Fonts

- Enunciat del projecte i apunts de classe de M03 (Programació): `Scanner`, bucles `while` / `do ... while` i arrays.
- Curs "Java desde cero" de Píldoras Informáticas, sobretot els vídeos de bucles i d'arrays bidimensionals (el tauler és com una matriu de files i columnes): https://www.youtube.com/playlist?list=PLU8oAlHdN5BktAXdEVCLUYzvDyqRQJ2lk
- Documentació de la classe `Random`, per entendre què torna `nextInt`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Random.html

Autors: Erik i Andrés.
