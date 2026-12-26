<h1 align="center"><img src="https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/Bundeswettbewerb_Internet_KeyVisual_Gelb.png" width="38" align="absmiddle" alt="">Spielpunkte</h1>

<p align="center"><strong>45. BWINF</strong> &nbsp;·&nbsp; 1. Runde &nbsp;·&nbsp; Aufgabe 3 &nbsp;·&nbsp; <strong>5/5 Punkte</strong></p>

<p align="center">
  <strong><a href="Doku.pdf">Doku (PDF)</a></strong> &nbsp;·&nbsp;
  <a href="https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf">Aufgabenblatt</a> &nbsp;·&nbsp;
  <a href="src/Spielpunkte.java">Quellcode</a>
</p>

<details>
<summary align="center">Auszug aus der Doku</summary>

[![Ausschnitt aus der ersten Seite mit Lösungsidee und Beispiel](doku/Vorschau.png)](Doku.pdf)

</details>

## Zählt die zweite Runde?

Im [Beispiel](beispiele/wechsel.txt) gibt es **3, 2 und 6 Punkte** zu gewinnen. Ziel sind **7 Punkte**.

- Wer Runde 1 **gewinnt**, hat vor dem Finale 3 oder 5 Punkte. In beiden Fällen entscheidet allein das Finale.
- Wer Runde 1 **verliert**, muss beide übrigen Runden gewinnen.

Unser Programm findet solche Spielverläufe und prüft, ob es Runden gibt, die immer unwichtig sind.

## Ausprobieren

Im Projektordner mit JDK 17 oder neuer ausführen:

```sh
java src/Spielpunkte.java beispiele/wechsel.txt
```

[Beispiele und Tests](doku/Hinweise.md) · [Änderungen](doku/Hinweise.md#änderungen-zur-abgabe) · [Lizenz](LICENSE)

<sub>[45. Bundeswettbewerb Informatik](https://bwinf.de/bundeswettbewerb/45/) &nbsp;·&nbsp; Logo &nbsp; [Bundesweite Informatikwettbewerbe](https://bwinf.de/bundeswettbewerb/downloads/)</sub>
