[Spielpunkte](../README.md) · [Doku (PDF)](../Doku.pdf)

# Beispiele und Tests

## Drei Spiele zum Vergleich

| Punkte | Ziel | Welche Runde ist unwichtig? | Dateien |
| --- | ---: | --- | --- |
| 3, 2, 6 | 7 | Die zweite, wenn die erste gewonnen wurde. | [Eingabe](../beispiele/wechsel.txt) · [Ausgabe](../beispiele/wechsel.out) |
| 2, 1, 6 | 5 | Die ersten beiden, denn nur der letzte Sieg zählt. | [Eingabe](../beispiele/sprung.txt) · [Ausgabe](../beispiele/sprung.out) |
| 2, 2, 2 | 4 | Keine, solange das Spiel noch offen ist. | [Eingabe](../beispiele/gleich.txt) · [Ausgabe](../beispiele/gleich.out) |

## Als JAR bauen und testen

Ein vollständiges JDK ab 17 mit `java`, `javac` und `jar` im Suchpfad genügt.
Die Skripte verwenden eine POSIX-Shell, `mktemp`, `cmp` und `diff`, etwa unter
macOS oder Linux. Im Projektordner (eine Ebene über dieser Datei) ausführen:

```sh
./bauen.sh
java -jar build/spielpunkte.jar beispiele/wechsel.txt
./testen.sh
```

Alternativ ohne Shell-Skripte, auch unter Windows:

```sh
javac --release 17 -encoding UTF-8 -d build src/Spielpunkte.java
java -cp build Spielpunkte beispiele/wechsel.txt
```

Die Skripte [bauen.sh](../bauen.sh) und [testen.sh](../testen.sh) benötigen keine externen Bibliotheken. Der Build setzt die Zeit im JAR
auf einen festen Wert. Der Test vergleicht zwei Builds mit demselben JDK byteweise.
Verschiedene JDK-Versionen können unterschiedliche JARs erzeugen.

## Eingabe und Ausgabe

Genau ein Dateipfad. Die UTF-8-Datei enthält drei Datenzeilen. Erst kommt die
Rundenzahl (mindestens 1), dann genau so viele Punktwerte, dann das Ziel.
Leerzeichen und Tabulatoren trennen die Punkte. Leerzeilen am Ende sind erlaubt.
Rundenzahl und Punkte müssen in einen Java-`int` passen, das Ziel in einen
`long`. Alle Werte sind ganzzahlig und nichtnegativ. Bei einem Aufruf- oder
Eingabefehler erscheint eine Meldung auf stderr, der Exitcode ist 2.

Die Rundennummern beginnen bei 1. Für jede Runde, die in mindestens einem
offenen Spiel unwichtig ist, gibt das Programm einen Verlauf aus. Die letzte
Zeile nennt alle Runden, die immer unwichtig sind, wenn sie erreicht werden.
Nie erreichte Runden bleiben außen vor.

## Algorithmus und Grenzen

Die [Doku](../Doku.pdf) erklärt die Tiefensuche. Für jeden offenen Spielstand
prüft eine zweite Suche, ob eine Auswahl späterer Siege den aktuellen Sieg
entscheidend machen kann. Fehlen noch `d` Punkte und bringt die aktuelle Runde
`p`, muss die spätere Summe zwischen `d − p` und `d − 1` liegen.

In Runde `i` gibt es bis zu `2^(i−1)` Anfänge und je `2^(n−i)` Fortsetzungen.
Das ergibt **O(n · 2^n) Zeit** und **O(n) Arbeitsspeicher** für Felder und
Rekursion. Große Spiele können sehr lange dauern oder den Java-Stack erschöpfen.

## Tests

[Vergleich.java](../test/Vergleich.java) berechnet für jede vollständige Folge von
Siegen und Niederlagen das Endergebnis. Für jeden Rundenanfang paart der Test
Folgen, die sich nur in der untersuchten Runde unterscheiden. Er prüft beide
Merkmale je Runde, die Zusammenfassung, die ausgegebenen Wege, Punktestände
und den jeweiligen Gegentest. Diese Referenz verwendet keine Intervallsuche.

`./testen.sh` prüft alle 57 342 Kombinationen aus 1 bis 6 Runden mit Werten
0 bis 3 und Zielen von 0 bis zur Summe plus 1. Hinzu kommen drei große
Zahlenfälle, die drei eigenen Dateien samt erwarteten Ausgaben, ungültige
Eingaben und CLI-Fehler. Einzelne zusätzliche kleine Dateien lassen sich
als Argumente angeben (höchstens 20 Runden für die Testreferenz).

## Änderungen zur Abgabe

Der Suchansatz und die Auswahl der Beispiele im Spielverlauf stammen aus der
Teamarbeit. Die ursprüngliche Fassung nutzte eine angepasste Java-Einlesevorlage
von BWINF und bot eine interaktive Dateiauswahl. Hier gibt es einen neuen
Dateileser, eine feste Kommandozeile, Eingabeprüfung und getrennt testbare
Ausgabe. Zwei nachgestellte Unterschiede:

* Bei den Punkten `1 2147483647` und Ziel `2` lief die Restsumme als `int` über.
  Die Abgabe meldete keine unwichtige Runde. Mit `long` erkennt das Programm
  korrekt, dass allein der zweite Sieg zählt.
* Zwei Leerzeichen zwischen `1` und `7` bei Ziel `8` führten im alten Leser
  zu einer `NumberFormatException`. Der neue Leser akzeptiert sie.

## Herkunft und Mitwirkung

Die Lösung entstand im Team. Die Mitwirkenden stehen in der [Doku](../Doku.pdf)
mit ihren Vornamen. Laut Abgabedokumentation half GPT-6.1-sol beim Laufzeitprototyp
und Claude bei Fehlersuche, Überarbeitung, Verlaufsausgabe und Dokumentation.
Bei der Vorbereitung für GitHub unterstützte Codex bei Einlesen, Zahlenbereich,
Tests und Texten. Diese Fassung ist keine offizielle BWINF-Lösung.

Die [MIT-Lizenz](../LICENSE) gilt für unseren Java-Code, die Skripte, Tests
und selbst erstellten Beispieldateien. Die Wettbewerbsdokumentation, ihre
Vorschau, die Begleittexte und BWINF-Material sind davon ausgenommen.
In der Doku wurden die Nachnamen, der Teamname und die Team-ID geschwärzt.

[Offizielles Material](https://bwinf.de/bundeswettbewerb/45/#c6579) · [Lösungshinweise (PDF)](https://bwinf.de/fileadmin/wettbewerbe/bundeswettbewerb/45/1_Runde/Loesungshinweise451.pdf)

[Hinweis zu den Aufgaben](https://bwinf.de/ueber-uns/bwinf/downloads/)  
Copyright BWINF - GI e.V. Lizenz: [CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/deed.de).

[Zurück zur Übersicht](../README.md)
