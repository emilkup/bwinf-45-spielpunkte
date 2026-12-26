<a href="https://bwinf.de/bundeswettbewerb/45/"><img align="right" width="100" height="100" src="https://bwinf.de/fileadmin/user_upload/BWINF/BWINF_Logo_2026.png" alt="Bundesweite Informatikwettbewerbe"></a>

# 45. BWINF – Spielpunkte

Unsere Lösung zu [Aufgabe 3](https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf) aus der ersten Runde des [45. Bundeswettbewerbs Informatik](https://bwinf.de/bundeswettbewerb/45/).

[**Doku lesen**](Doku.pdf) · 7 Seiten mit Lösungsidee, Beispielen und Quellcode

<details>
<summary>Auszug aus der ersten Seite</summary>

[![An einem Spiel mit drei Runden zeigt die Tabelle, wann die zweite Runde den Ausgang ändern kann.](doku/Vorschau.png)](Doku.pdf)

</details>

## Wann ist eine Runde egal?

In unserem [Beispiel](beispiele/wechsel.txt) gibt es der Reihe nach **3, 2 und 6 Punkte**. Zum Sieg braucht man **7**.

Wer die erste Runde gewinnt, hat vor der letzten entweder 3 oder 5 Punkte. In beiden Fällen entscheidet allein die letzte Runde. Wer die erste verliert, muss dagegen beide übrigen Runden gewinnen.

So lässt sich das Beispiel ab JDK 17 ausprobieren:

```sh
java src/Spielpunkte.java beispiele/wechsel.txt
```

Die Doku zeigt den Stand der Abgabe. [Hier steht, was sich seitdem geändert hat](doku/Hinweise.md#änderungen-zur-abgabe).

[Quellcode](src/Spielpunkte.java) · [Beispiele und Tests](doku/Hinweise.md) · [MIT-Lizenz für den Code](LICENSE)

<sub>Logo · [Bundesweite Informatikwettbewerbe](https://bwinf.de/ueber-uns/bwinf/downloads/)</sub>
