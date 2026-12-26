import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.HashSet;

public class Vergleich {
    private static int cases;

    // Bit i = 1 bedeutet Sieg in Runde i. Vollständige Folgen auch nach
    // vorzeitiger Entscheidung auszuwerten ist bei nichtnegativen Punkten äquivalent.
    private static boolean[] outcomes(int[] scores, long goal) {
        if (scores.length > 20) throw new IllegalArgumentException("Nur kleine Testspiele.");
        boolean[] win = new boolean[1 << scores.length];
        for (int mask = 0; mask < win.length; mask++) {
            long sum = 0;
            for (int i = 0; i < scores.length; i++) {
                if ((mask & (1 << i)) != 0) sum += scores[i];
            }
            win[mask] = sum >= goal;
        }
        return win;
    }

    private static final int DECIDED = 0, IMPORTANT = 1, IRRELEVANT = 2;

    // Gleicher Anfang, gleiche Fortsetzung, nur ein vertauschtes Rundenergebnis.
    private static int classify(boolean[] win, int i, int prefix) {
        int bit = 1 << i;
        boolean open = false;
        for (int m = prefix; m < win.length; m += 2 * bit) {
            if (win[m] != win[m | bit]) return IMPORTANT;
            if (win[m] != win[prefix]) open = true;
        }
        return open ? IRRELEVANT : DECIDED;
    }

    private static void require(boolean condition, String detail) {
        if (!condition) throw new AssertionError(detail);
    }

    private static void check(int[] scores, long goal) {
        try {
            var bytes = new ByteArrayOutputStream();
            var out = new PrintStream(bytes, false, StandardCharsets.UTF_8);
            var solver = new Spielpunkte(scores, goal, out);
            solver.solve();
            var lines = bytes.toString(StandardCharsets.UTF_8).lines().iterator();
            require(lines.next().equals("Runden: " + scores.length + ", Punkteziel: " + goal), "Kopf");
            boolean[] win = outcomes(scores, goal);
            List<Integer> always = new ArrayList<>();
            var pending = new HashSet<Integer>();
            for (int i = 0; i < scores.length; i++) {
                boolean someImportant = false, someIrrelevant = false;
                for (int prefix = 0; prefix < (1 << i); prefix++) {
                    int state = classify(win, i, prefix);
                    someImportant |= state == IMPORTANT;
                    someIrrelevant |= state == IRRELEVANT;
                }
                require(solver.wasImportant[i] == someImportant, "wichtig " + i);
                require(solver.wasUnimportant[i] == someIrrelevant, "unwichtig " + i);
                if (someIrrelevant && !someImportant) always.add(i + 1);
                if (someIrrelevant) pending.add(i);
            }
            // Die Tiefensuche kann einen Zeugen für eine spätere Runde zuerst finden.
            if (pending.isEmpty()) require(lines.next().equals(
                    "Es gibt keinen Spielverlauf mit einer unwichtigen Runde bei offenem Spielausgang."),
                    "Negativmeldung");
            while (!pending.isEmpty()) {
                String header = lines.next();
                int i = Integer.parseInt(header.split(" ")[1]) - 1;
                require(pending.remove(i) && header.equals("Runde " + (i + 1)
                        + " ist unwichtig bei folgendem Spielverlauf:"), "Beispielkopf");
                long score = 0;
                int prefix = 0, j = 0;
                while (score < goal) {
                    require(j < scores.length, "Kein Sieg");
                    int state = classify(win, j, prefix);
                    require(state != DECIDED, "Spiel schon beendet");
                    if (j == i) require(state == IRRELEVANT, "Falscher Zeuge");
                    String line = lines.next();
                    boolean won = line.contains(": gewonnen");
                    if (won) {
                        score += scores[j];
                        prefix |= 1 << j;
                    }
                    if (j >= i) require(won == (j > i), "Fortsetzung");
                    require(line.equals("Runde " + (j + 1) + (won ? ": gewonnen" : ": verloren")
                            + " (Stand " + score + ")" + (i == j ? " <- unwichtig" : "")), "Stand");
                    j++;
                }
                require(j > i && win[prefix] && win[prefix | (1 << i)], "Gegenprobe");
                require(lines.next().equals("Spiel gewonnen. Mit Sieg in Runde " + (i + 1)
                        + " wäre es genauso ausgegangen."), "Kommentar");
            }
            require(lines.next().equals("Immer unwichtige Runden: "
                    + (always.isEmpty() ? "keine" : always.toString())), "Zusammenfassung");
            require(!lines.hasNext(), "Zusatzzeilen");
            cases++;
        } catch (AssertionError | RuntimeException e) {
            throw new AssertionError(Arrays.toString(scores) + ", Ziel " + goal, e);
        }
    }

    private static void enumerate(int[] points, int pos, int sum) {
        if (pos == points.length) {
            for (int goal = 0; goal <= sum + 1; goal++) check(points, goal);
            return;
        }
        for (int p = 0; p <= 3; p++) {
            points[pos] = p;
            enumerate(points, pos + 1, sum + p);
        }
    }

    private static void invalid(String... lines) {
        try {
            Spielpunkte.read(List.of(lines), System.out);
            throw new AssertionError("Ungültige Eingabe akzeptiert: " + Arrays.toString(lines));
        } catch (IllegalArgumentException expected) {
            // Der Leser muss diese Eingabe ablehnen.
        }
    }

    public static void main(String[] args) throws Exception {
        for (int n = 1; n <= 6; n++) enumerate(new int[n], 0, 0);
        System.out.println(cases + " vollständige Kleinfälle geprüft.");
        check(new int[]{1, Integer.MAX_VALUE}, 2);
        check(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}, 4_294_967_294L);
        check(new int[]{2}, Long.MAX_VALUE);
        var buffer = new ByteArrayOutputStream();
        var out = new PrintStream(buffer, false, StandardCharsets.UTF_8);
        Spielpunkte.read(List.of(" 2", " 1  \t  7 ", "  8 ", "", "  "), out).solve();
        var expected = new ByteArrayOutputStream();
        new Spielpunkte(new int[]{1, 7}, 8, new PrintStream(expected, false, StandardCharsets.UTF_8)).solve();
        require(Arrays.equals(buffer.toByteArray(), expected.toByteArray()), "Trennzeichen");
        invalid("0", "", "2");
        invalid("2", "1", "3");
        invalid("1", "7 9", "2");
        invalid("1", "-1", "0");
        invalid("1", "1", "-5");
        invalid("1", "2147483648", "1");
        invalid("1", "eins", "1");
        invalid("1", "1");
        invalid("1", "1", "1", "2");
        for (String file : args) {
            List<String> lines = Files.readAllLines(Path.of(file));
            Spielpunkte.read(lines, System.out);
            int[] scores = Arrays.stream(lines.get(1).trim().split("\\s+"))
                    .mapToInt(Integer::parseInt).toArray();
            check(scores, Long.parseLong(lines.get(2).trim()));
        }
        System.out.println("OK: " + cases + " Spiele inkl. " + args.length + " Dateien, Eingabetests bestanden.");
    }
}
