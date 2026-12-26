import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Überarbeitete Teamlösung zum 45. Bundeswettbewerb Informatik, Runde 1, Aufgabe 3.
public class Spielpunkte {
    private final int[] points;
    private final long pointsNeeded;
    private final PrintStream out;
    private final boolean[] path;
    final boolean[] wasImportant;
    final boolean[] wasUnimportant;

    Spielpunkte(int[] points, long target, PrintStream out) {
        this.points = points;
        this.pointsNeeded = target;
        this.out = out;
        path = new boolean[points.length];
        wasImportant = new boolean[points.length];
        wasUnimportant = new boolean[points.length];
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Aufruf: java -jar spielpunkte.jar DATEI");
            System.exit(2);
        }
        try {
            read(Files.readAllLines(Path.of(args[0])), System.out).solve();
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Eingabefehler: " + e.getMessage());
            System.exit(2);
        }
    }

    static Spielpunkte read(List<String> lines, PrintStream out) {
        if (lines.size() < 3 || lines.stream().skip(3).anyMatch(line -> !line.isBlank())) {
            throw new IllegalArgumentException("Drei Datenzeilen erwartet.");
        }
        try {
            int n = Integer.parseInt(lines.get(0).strip());
            String[] values = lines.get(1).strip().split("\\s+");
            if (n < 1 || n != values.length) {
                throw new IllegalArgumentException("Rundenzahl und Punkteliste passen nicht zusammen.");
            }
            int[] scores = new int[n];
            for (int i = 0; i < n; i++) {
                scores[i] = Integer.parseInt(values[i]);
                if (scores[i] < 0) {
                    throw new IllegalArgumentException("Negative Rundenpunkte sind nicht erlaubt.");
                }
            }
            long target = Long.parseLong(lines.get(2).strip());
            if (target < 0) {
                throw new IllegalArgumentException("Das Ziel muss mindestens null sein.");
            }
            return new Spielpunkte(scores, target, out);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Ganze Zahlen im zulässigen Bereich erwartet.");
        }
    }

    void solve() {
        out.println("Runden: " + points.length + ", Punkteziel: " + pointsNeeded);
        dfs(0, 0);

        boolean foundExample = false;
        List<Integer> rounds = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {
            if (wasUnimportant[i]) {
                foundExample = true;
            }
            if (wasUnimportant[i] && !wasImportant[i]) {
                rounds.add(i + 1);
            }
        }
        if (!foundExample) {
            out.println("Es gibt keinen Spielverlauf mit einer unwichtigen Runde bei offenem Spielausgang.");
        }
        if (rounds.isEmpty()) {
            out.println("Immer unwichtige Runden: keine");
        } else {
            out.println("Immer unwichtige Runden: " + rounds);
        }
    }

    /**
     * berechnet die übrigen Punkte ab Runde index
     */
    private long pointsLeft(int index) {
        long sum = 0;
        for (int i = index; i < points.length; i++) {
            sum += points[i];
        }
        return sum;
    }

    private void dfs(long currentPoints, int index) {
        // Spiel gewonnen
        if (currentPoints >= pointsNeeded) {
            return;
        }
        // Ziel ist nicht mehr erreichbar
        if (currentPoints + pointsLeft(index) < pointsNeeded) {
            return;
        }

        // ist die Runde wichtig?
        if (isImportant(currentPoints, index)) {
            wasImportant[index] = true;
        } else if (!wasUnimportant[index]) {
            wasUnimportant[index] = true;
            printCourse(index);
        }

        // Runde verlieren
        path[index] = false;
        dfs(currentPoints, index + 1);

        // Runde gewinnen
        path[index] = true;
        dfs(currentPoints + points[index], index + 1);
    }

    /**
     * gibt einen ganzen Spielverlauf aus, bei dem Runde round unwichtig ist
     */
    private void printCourse(int round) {
        out.println("Runde " + (round + 1) + " ist unwichtig bei folgendem Spielverlauf:");
        long score = 0;
        int i = 0;
        // weiterspielen, solange das Spiel noch nicht entschieden ist
        while (score < pointsNeeded && score + pointsLeft(i) >= pointsNeeded) {
            boolean won;
            if (i < round) {
                won = path[i]; // so wie in der DFS gespielt
            } else if (i == round) {
                won = false; // die unwichtige Runde wird verloren
            } else {
                won = true; // danach wird alles gewonnen
            }

            if (won) {
                score += points[i];
                out.print("Runde " + (i + 1) + ": gewonnen");
            } else {
                out.print("Runde " + (i + 1) + ": verloren");
            }
            out.print(" (Stand " + score + ")");
            if (i == round) {
                out.print(" <- unwichtig");
            }
            out.println();
            i++;
        }
        out.println("Spiel gewonnen. Mit Sieg in Runde " + (round + 1) + " wäre es genauso ausgegangen.");
    }

    /**
     * true, falls die Runde index beim Stand currentPoints wichtig ist
     */
    private boolean isImportant(long currentPoints, int index) {
        long missing = pointsNeeded - currentPoints;
        long min = missing - points[index];
        long max = missing - 1;
        // gesucht: Summe der späteren Siege zwischen min und max
        return findSum(min, max, 0, index + 1);
    }

    /**
     * probiert die späteren Runden mit Gewinn und Verlust durch
     */
    private boolean findSum(long min, long max, long sum, int index) {
        // Summe ist im Bereich -> gefunden
        if (sum >= min) {
            return true;
        }
        // keine Runden mehr übrig
        if (index >= points.length) {
            return false;
        }
        // Runde gewinnen (nur wenn wir dann nicht über max kommen)
        if (sum + points[index] <= max) {
            if (findSum(min, max, sum + points[index], index + 1)) {
                return true;
            }
        }
        // Runde verlieren
        return findSum(min, max, sum, index + 1);
    }

}
