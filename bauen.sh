#!/bin/sh
set -eu
cd "$(dirname "$0")"
export TZ=UTC
mkdir -p build
work=$(mktemp -d build/tmp.XXXXXXXX)
trap 'rm -rf "$work"' EXIT
javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d "$work" src/Spielpunkte.java
jar --create --file "$work/spielpunkte.jar" --date=2026-01-01T00:00:00Z \
    --main-class Spielpunkte -C "$work" Spielpunkte.class
mv "$work/spielpunkte.jar" build/spielpunkte.jar
