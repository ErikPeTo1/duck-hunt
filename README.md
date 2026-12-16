# Duck Hunt

Joc per terminal en Java, fet en parella per a M03 (Programació) de DAM1.

El jugador (**J**) ha de rescatar el pollet (**D**) abans que la guineu (**G**) l'atrapi, i després portar-lo fins a la sortida (**X**).

## Com s'executa

Cal tenir Java 11 o més nou. Des de la carpeta del projecte:

```
java DuckHunt.java
```

No cal compilar abans: amb Java 11 o més, `java` executa directament el fitxer `.java`.

## Com es juga

1. Tries la mida del tauler: ample entre 20 i 40 i alt entre 10 i 20. Si poses un número fora de rang o una cosa que no és un número, te'l torna a demanar.
2. El joc col·loca J, D, G i X a l'atzar, cadascuna en una casella diferent.
3. A cada torn escrius una tecla i prems Enter:

| Tecla | Moviment |
|---|---|
| W | amunt |
| A | esquerra |
| S | avall |
| D | dreta |

4. Després de cada moviment teu, la guineu es mou una casella cap al pollet. No pot passar per sobre teu: si li tapes el camí, intenta esquivar-te.
5. Quan arribes al pollet, la J desapareix i a partir d'aquí mous la D.

**Guanyes** si portes el pollet fins a la X.
**Perds** si la guineu arriba al pollet (també si tu li portes el pollet a sobre).

En acabar, et diu quants moviments has fet.

### Exemple de tauler (20x10)

```
.........J..........
....................
....................
X..................G
....................
....................
..................D.
....................
....................
....................
Moviment (W A S D):
```

| Símbol | Què és |
|---|---|
| `J` | jugador |
| `D` | pollet |
| `G` | guineu |
| `X` | sortida |
| `.` | casella buida |

## Com està organitzat el codi

Tot el joc és a `DuckHunt.java`, dins del `main`. Cada part està marcada amb un comentari que diu de quina fase és i qui l'ha fet.

El bucle de joc és un `while (!acabat)` i a cada torn fa això:

1. Dibuixar el tauler.
2. Llegir la tecla.
3. Moure la J (o la D, si ja està rescatat) i sumar el moviment al comptador.
4. Mirar si s'ha guanyat o perdut.
5. Si no s'ha acabat, moure la guineu.
6. Tornar a mirar si s'ha guanyat o perdut.

## Fases i repartiment

Vam dividir el projecte en 8 fases. Cada fase té el seu issue i la seva branca, amb un README que explica què es va fer i com.

| Fase | Què fa | Qui | Branca | Issue |
|---|---|---|---|---|
| 1 | Mida del tauler | Erik | `fase-1` | #2 |
| 2 | Col·locar les figures a l'atzar | Andrés | `fase-2` | #3 |
| 3 | Dibuixar el tauler | Erik | `fase-3` | #4 |
| 4 | Bucle de joc i moure la J | Andrés | `fase-4` | #5 |
| 5 | Moure la guineu | Erik | `fase-5` | #6 |
| 6 | Rescat del pollet | Andrés | `fase-6` | #7 |
| 7 | Guanyar / perdre | Erik | `fase-7` | #8 |
| 8 | Comptador de moviments | Andrés | `fase-8` | #9 |

## Autors

Erik i Andrés.
