#!/bin/sh
set -eu
cd "$(dirname "$0")"
./bauen.sh
work=$(mktemp -d build/test.XXXXXXXX)
trap 'rm -rf "$work"' EXIT
jar=build/spielpunkte.jar
cp "$jar" "$work/erster-build.jar"
./bauen.sh
cmp "$work/erster-build.jar" "$jar"
echo "Zwei Builds sind bytegleich."
javac --release 17 -encoding UTF-8 -Xlint:all -Werror -cp "$jar" -d "$work" test/Vergleich.java
java -Xmx256m -cp "$work:$jar" Vergleich beispiele/*.txt "$@"
for file in beispiele/*.txt; do
    java -Dfile.encoding=UTF-8 -jar "$jar" "$file" > "$work/ist"
    diff -u "${file%.txt}.out" "$work/ist"
done
check_error() {
    result=0
    java -jar "$jar" "$@" > "$work/out" 2> "$work/err" || result=$?
    test "$result" = 2 && test ! -s "$work/out" && test -s "$work/err" || exit 1
}
printf '2\n3\n2\n' > "$work/falsch"
check_error
check_error "$work/fehlt"
check_error "$work/falsch"
echo "Beispielausgaben und Fehlercodes stimmen."
