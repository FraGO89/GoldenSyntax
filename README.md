# Golden Syntax – dein erster Kotlin-Shop

## Sofort starten

Entpacke das ZIP in einen neuen Ordner. Öffne das Terminal im Ordner mit GoldenSyntax.jar und starte die Konsole mit `java -jar GoldenSyntax.jar`. Dafür brauchst du Java 21 oder neuer. Auf dem Mac kannst du auch Start.command öffnen. Falls macOS den Doppelklick blockiert, verwende den Terminalbefehl.

Die JAR enthält die Kotlin-Laufzeit und funktioniert offline. Sie ist eine Momentaufnahme. Verwende nach Änderungen am Quellcode IntelliJ oder Gradle.

## In IntelliJ starten

1. Öffne über File → Open den entpackten Ordner GoldenSyntax mit build.gradle.kts. Verwende einen neuen Ordner, damit keine alten IDE-Einstellungen übernommen werden.
2. Wähle unter File → Project Structure → Project SDK ein JDK 21 oder 25. Unter Settings → Build, Execution, Deployment → Build Tools → Gradle wählst du den Wrapper und dasselbe JDK als Gradle JVM.
3. Warte auf die Gradle-Synchronisierung. Der erste Import benötigt Internet. Öffne src/main/kotlin/main.kt und starte fun main() über das grüne Dreieck. Klicke zur Eingabe in die Run-Konsole.

Alternativ im Terminal auf macOS oder Linux mit `sh gradlew --console=plain run` starten. Unter Windows verwende `.\gradlew.bat --console=plain run`.

## Änderungen am Build

Der Wrapper legt Gradle 9.2.1 fest. Das Kotlin-Plugin wurde von 1.9.24 auf 2.3.0 aktualisiert. Java und Kotlin erzeugen beide Bytecode für JVM 21, auch wenn Gradle mit JDK 25 läuft. Die elf Kotlin-Quelldateien sind unverändert.

## Probiere es aus

- Wähle 1, gib Mia und danach Test12 ein. Wähle 2 und dann Produkt 1. Wiederhole das mit 2 und Produkt 2. Der Warenkorb zeigt 12,90 € + 9,50 € = 22,40 €.
- Wähle 4, ein Produkt, 1 bis 5 Sterne und einen kurzen Text. Mit 1 und nochmals 1 siehst du die Rezension.
- Melde dich über 0 ab. Melde dich als Alex mit Shop42 an. Wähle 4, Produkt 7 und Menge 3. Der Bestand steigt von 1 auf 4.
- Erstelle nach dem Abmelden über 2 ein eigenes Konto. Probiere zuerst Alter 11 und wähle danach erneut 2 für Alter 12.

## So liest du den Code

1. In main.kt erzeugt val shop = Shop() genau einen Shop. Die Schleife while (true) zeigt das Menü wiederholt. return verlässt die aktuelle Funktion. Deshalb führt die 0 im Kundenmenü zum Startmenü zurück.
2. Shop.kt enthält die Konten und das Sortiment. Eine Map verbindet jede Nummer mit einem Produkt. sortedBy ändert die Reihenfolge der Anzeige, filter wählt passende Produkte aus. Die Nummern bleiben dabei gleich.
3. Lies Produkt.kt und danach Roman.kt. Die abstrakte Klasse Produkt gibt die gemeinsamen Eigenschaften vor. Roman ergänzt das Genre und setzt mit override die Beschreibung um. Lehrbuch, Kopfhoerer und Kamera funktionieren nach demselben Prinzip.
4. Konto.kt prüft Passwort und Alter. Kunde.kt verwaltet Warenkorb und Rezensionen. Betreiber.kt enthält die drei Lagerfunktionen. Eingaben.kt prüft Konsoleneingaben. Ein ungültiger Zahlenwert wird durch toIntOrNull() zu null und die Frage erscheint erneut.
5. Als erste eigene Änderung kannst du im init-Block in Shop.kt eine beispiel-Zeile kopieren. Ändere Titel, Centbetrag und Rezension. Starte neu und suche dein Produkt in der Preisansicht.

## Grenzen des Übungsprojekts

Die Daten bleiben beim Abmelden erhalten und gehen beim Beenden verloren. Das Alter ist eine Selbstauskunft. Passwörter werden im Speicher als Klartext gehalten und sind beim Tippen sichtbar. Verwende ausschließlich Testdaten. Die Zahlungsart ist ein Textfeld. Es gibt keine echte Bezahlung und keine Reservierung durch den Warenkorb. Neue Artikel starten ohne erfundene Kundenmeinung. Die acht Startartikel enthalten jeweils eine Beispielrezension.

## Komponenten

GoldenSyntax.jar enthält die Kotlin-Standardbibliothek 2.3.0 von JetBrains. Der Gradle Wrapper stammt aus Gradle 9.2.1. Beide verwenden die Apache-Lizenz 2.0, siehe Apache-2.0.txt.
