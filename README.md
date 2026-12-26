<h1 align="center"><img src="https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/Bundeswettbewerb_Internet_KeyVisual_Gelb.png" width="38" align="absmiddle" alt="">Spielpunkte</h1>

<p align="center"><strong>45th BWINF</strong> &nbsp;·&nbsp; Round 1 &nbsp;·&nbsp; Task 3 &nbsp;·&nbsp; <strong>5/5 points</strong></p>

<p align="center">
  <strong><a href="Doku.pdf">Solution write-up (PDF, German)</a></strong> &nbsp;·&nbsp;
  <a href="https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Aufgaben451.pdf">Problem statement (German)</a> &nbsp;·&nbsp;
  <a href="src/Spielpunkte.java">Source code</a>
</p>

<details>
<summary align="center">Preview of the write-up</summary>

[![Excerpt from the first page showing the solution approach and an example](doku/Vorschau.png)](Doku.pdf)

</details>

## Does the second round matter?

In [this example](beispiele/wechsel.txt), the three rounds are worth **3, 2 and 6 points**. A player needs **7 points** to win the game.

- After **winning the first round**, the player enters the final round with either 3 or 5 points. Either way, the final round alone decides the game.
- After **losing the first round**, the player must win both remaining rounds to reach the target.

Our program finds situations where winning or losing a round makes no difference to the outcome. It also identifies rounds that never matter, regardless of how the game unfolds.

## Running the example

The command below runs from the project root and requires JDK 17 or later.

```sh
java src/Spielpunkte.java beispiele/wechsel.txt
```

[Examples and tests (German)](doku/Hinweise.md) · [Changes since submission (German)](doku/Hinweise.md#änderungen-zur-abgabe) · [MIT License](LICENSE)

<sub>[Bundeswettbewerb Informatik](https://bwinf.de/bundeswettbewerb/45/) &nbsp;·&nbsp; Logo by [Bundesweite Informatikwettbewerbe](https://bwinf.de/bundeswettbewerb/downloads/)</sub>
