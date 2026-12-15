# Duck Hunt · Fase 2: col·locar figures a l'atzar

Joc per terminal en Java: el Jugador (J) ha de rescatar el pollet (D) abans que la guineu (G) i portar-lo a la sortida (X).

Aquesta branca és la meva fase, la 2 (Andrés / Pistacho). Issue: #3.

Executar: `java DuckHunt.java`

## Què he fet

Quan l'Erik ja tenia la fase 1 (demanar la mida del tauler), jo em vaig encarregar de posar-hi les quatre figures: J, D, G i X. He fet que cada una surti en una casella a l'atzar i que mai n'hi hagi dues a la mateixa.

De moment el programa només escriu les coordenades de cada figura; ho vaig deixar així per poder comprovar que funcionava. El tauler el dibuixa l'Erik a la fase 3.

## Com ho he fet

- He creat un `Random atzar` i faig servir `nextInt(ample)` per a la x i `nextInt(alt)` per a la y.
- La J la poso directament, perquè encara no hi ha res al tauler.
- Les altres tres les vaig posar dins d'un `do ... while`: trio una casella i, si coincideix amb alguna figura que ja hi és, torno a tirar.
- Vaig fer que cada figura només comprovi les d'abans: D mira J, G mira J i D, X mira les tres.
- He fet servir les variables que vam acordar amb l'Erik a l'issue #1 (`jx`, `jy`, `dx`, `dy`...), així ell les pot fer servir directament quan dibuixa.

## Complicacions

**Figures a la mateixa casella.** Em vaig adonar que si només tirava el `Random` quatre cops, dues figures podien caure al mateix lloc i, al dibuixar el tauler, se'n perdria una. Per això vaig posar cada figura dins d'un `do ... while` que repeteix fins que la casella està lliure.

**`nextInt` i els límits.** Dubtava entre `nextInt(ample)` i `nextInt(ample - 1)`. `nextInt(n)` dona de 0 a n-1, i com que el tauler va de 0 a `ample - 1`, amb `nextInt(ample)` ja n'hi ha prou. Vaig veure que amb `ample - 1` la última columna no sortiria mai, i que si hi sumava 1 em sortia del tauler.

**Git i les branques.** El primer cop vaig pujar la fase directament a `main` i, a més, se'm va esborrar el README sense adonar-me'n. Ara cada fase va a la seva branca (`fase-1`, `fase-2`, ...) i `main` es queda buit fins que tinguem el joc sencer i depurat.

## Proves

L'he executat unes quantes vegades amb el tauler de 20x10 (el més petit, on és més fàcil que coincideixin) i escrivint lletres i números fora de rang a la mida, per veure que la fase 1 ho continua demanant bé. Cada cop surten coordenades diferents i cap de repetida.

## Fonts que vaig fer servir

- Enunciat del projecte i apunts de classe de M03 (Programació): `Scanner`, bucles `while` / `do ... while` i arrays.
- Curs "Java desde cero" de Píldoras Informáticas, sobretot els vídeos de bucles i d'arrays bidimensionals (el tauler és com una matriu de files i columnes): https://www.youtube.com/playlist?list=PLU8oAlHdN5BktAXdEVCLUYzvDyqRQJ2lk
- Documentació de la classe `Random`, per entendre què torna `nextInt`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Random.html

Autors: Erik i Andrés.
