fun main() { // Startpunkt des Programms - Programm starten
    val shop = Shop() // Variable mit Variablenname "shop", die nicht neu zugewiesen werden kann - kein anderer Shop kann der Variable zugeordnet werden - diese val erstellt ein neues Objekt der Klasse Shop
    println("Willkommen bei Golden Syntax!") // wird in der Konsole gedruckt
    while (true) { // eine while-Schleife läuft, solange ihre Bedingung wahr ist - da true immer wahr ist, wird das Menü immer angezeigt, bis die Funktion durch return beendet wird.
        println("\n1 Einloggen | 2 Kundenkonto erstellen | 0 Beenden") // \n erzeugt einen Zeilenumbruch und druckt das Login-Menü
        when (zahl("Auswahl", 0..2)) { // die Funktion zahl() fragt eine Zahl ab, 0..2 bedeutet, dass die Zahlen 0,1,2 erlaubt sind, when entscheidet anschließend, was passieren soll
            1 -> einloggen(shop) // der -> Pfeil bedeutet "Dann führe aus"
            2 -> registrieren(shop)
            0 -> return //beendet die aktuelle Funktion
        }
    }
}

fun registrieren(shop: Shop) { // Funktion, die ein neues Kundenkonto erstellt; shop: Shop ist ein Parameter - ein Parameter ist eine Information, die eine Funktion von außen bekommt
    val alter = zahl("Alter", 0..130) //Variable, die nicht neu zugewiesen werden kann, der Benutzer soll sein ALter eingeben. Die zahlen sind von 0 bis einschließlich 130.
    if (alter < 12) { // Bedingungsabfrage, Mindestalter wird geprüft: wenn das Alter unter 12 ist, wird der Ausdruck in println () in der Konsole ausgegeben
        println("Zugang erst ab 12 Jahren.") // Konsolenausgabe
        return // beendet die Funktion "fun registrieren", danach erscheint wieder das Hauptmenü.
    }
    val name = text("Benutzername") // Variable, die nicht neu zugewiesen werden kann, fragt den Benutzernamen ab. Der vom Nutzer eingegebene Name wird in der Variable "name" gespeichert
    if (shop.findeKonto(name) != null) { // Bedingungsabfrage: wenn der shop ein Konto mit diesem Benutzernamen gefunden hat, wird zurück auf Anfang gesetzt und die Registrierung abgebrochen
        println("Name bereits vergeben.") // Konsolenausgabe
        return // wird zurück auf Anfang gesetzt
    }
    val passwort = text("Demo-Passwort") // Variable für das Demo-Passwort
    val zahlungsart = text("Zahlungsart (z. B. Rechnung, keine Bankdaten)") // Variable für die Zahlungsart
    shop.konten.add(Kunde(name, passwort, alter, zahlungsart))
    println("Konto erstellt. Du kannst dich jetzt einloggen.")
}

fun einloggen(shop: Shop) {
    val konto = shop.findeKonto(text("Benutzername"))
    val passwort = text("Passwort") // speichert passwort
    if (konto == null || !konto.darfEinloggen(passwort)) { //Bedingungsabfrage, wenn das Konto nicht existiert, ODER II wenn die ANmeldung nicht erlaubt ist, wird die Anmeldung abgebrochen
        println("Anmeldung fehlgeschlagen.") // Konsolenausgabe
        return // wird zurück auf Anfang gesetzt
    }
    // SMART CAST: Kotlin erkennt automatisch den genaueren Datentyp und kann das KOnto entsprechend verwenden.
    // Kotlin erkennt nach 'is' die konkrete Kontoart.
    when (konto) {
        is Kunde -> kundenMenue(shop, konto) // Prüfung, zu welcher Klasse das Konto gehört
        is Betreiber -> betreiberMenue(shop, konto) // ist das Konto ein Betreiber, öffnet sich das Betreibermenü.
    }
}

fun produktWaehlen(shop: Shop): Int? { // Funktion zur Produktauswahl
    if (shop.produkte.isEmpty()) { // Bedingungsabfrage, wenn keine Produkte vorhanden sind ("isempty ist true"), dann wird die Funktion beendet und null zurückgegeben
        println("Sortiment leer.") //Konsolenausgabe
        return null // Funktion wird beendet und null zurückgegeben
    }
    for ((id, produkt) in shop.produkte) println("#$id ${produkt.name}") // for-Schleife geht nacheinander durch alle Einträge - bei (id, produkt) werden die ID und das dazugehörige Produkt direkt in zwei Variablen aufgeteilt - sogenanntes Destructuring.
    val id = zahl("Produkt-ID", 1..Int.MAX_VALUE) //
    if (id in shop.produkte) return id // Bedingungsprüfung, ob die eingegebene ID als Schlüssel in der Map vorhanden ist
    println("Unbekannte Produkt-ID.") // Konsolenausgabe, wenn die ID nicht vorhanden ist
    return null // Fehlermeldung und null wird zurückgegeben
}

fun kundenMenue(shop: Shop, kunde: Kunde) { // Kundenmenü, diese Funktion bekommt zwei Paramter: shop ist der aktuelle Shop und kunde ist der aktuell angemeldete Kunde
    while (true) { // das Kundenmenü wird so lange wiederholt, bis sich der Kunde abmeldet (0 Abmelden)
        println("\n1 Sortiment | 2 Einlegen | 3 Warenkorb | 4 Bewerten | 5 Korb leeren | 0 Abmelden")
        when (zahl("Auswahl", 0..5)) { // entscheidet zwischen den folgenden Möglichkeiten
            0 -> return // Kundenmenü wird beendet, zurück zum Hauptmenü
            1 -> shop.anzeigen() // das Sortiment des shops soll ausgegeben werden
            2 -> {
                val id = produktWaehlen(shop) ?: continue // ? wird Elvis-Operator genannt: wenn eine Produkt-ID zurückgegeben wird, speichere sie. Wenn null zurückgegeben wird, springe zum nächsten Schleifendurchlauf- springe zurück zum Kundenmenü
                kunde.einlegen(shop.produkte.getValue(id)) // getValue holt das Produkt, das zur eingegebenen ID gehört
            }
            3 -> kunde.zeigeKorb() // ANzeige des Warenkorbs des Kunden
            4 -> {
                val id = produktWaehlen(shop) ?: continue //Produktauswahl
                val sterne = zahl("Sterne", 1..5) // Sterneauswahl
                kunde.bewerten(shop.produkte.getValue(id), sterne, text("Rezension")) // Text-Rezension schreiben
                println("Bewertung gespeichert.") // Konsolenausgabe
            }
            5 -> {
                kunde.warenkorb.clear() // Warenkorb leeren: clear entfernt alle Elemente aus einer veränderbaren Sammlung
                kunde.zeigeKorb() // neue ANzeige des (noch leeren) Warenkorbs
            }
        }
    }
}

fun betreiberMenue(shop: Shop, betreiber: Betreiber) { // Funktion zur Verwaltung des Shops
    while (true) { // Codeblock wird wiederholt
        println("\n1 Sortiment | 2 Hinzufügen | 3 Löschen | 4 Nachbestellen | 0 Abmelden") //KOnsolenausgabe
        when (zahl("Auswahl", 0..4)) { //entscheidet zwischen den Auswahlmöglichkeiten
            0 -> return // zurück zum Betreiberhauptmenü
            1 -> shop.anzeigen() // Anzeige des Shops
            2 -> {
                betreiber.hinzufuegen(shop, neuesProdukt()) //neues Produkt wird hinzugefügt
                println("Produkt aufgenommen.")
            }
            3 -> {
                val id = produktWaehlen(shop) ?: continue // Variable zur Produktauswahl
                betreiber.loeschen(shop, id) // Produkte-ID wird gelöscht
                println("Produkt gelöscht.") // Konsolenausgabe
            }
            4 -> {
                val id = produktWaehlen(shop) ?: continue //Variable zur Produktauswahl
                val produkt = shop.produkte.getValue(id) //Ein Produkt wird gewählt und in der Variable produkt gespeichert
                if (produkt.bestand == Int.MAX_VALUE) { // Bedingungsabfrage: Wenn der Lagerbestand eine größtmögliche Int-Zahl erreicht hat, kann keine weitere Menge hinzugefügt werden
                    println("Lager voll.") //Konsolenausgabe
                    continue
                }
                val menge = zahl("Menge", 1..(Int.MAX_VALUE - produkt.bestand)) //Overflow (Integer-Überlauf): Variable die verhindert, dass bei einem nicht negativen Bestand die Summe zu groß für den Datentyp Int wird.
                betreiber.nachbestellen(produkt, menge) // Produkt und die gewünschte Menge werden der Methode nachbestellen übergeben
                println("Neuer Bestand: ${produkt.bestand}") // Konsolenausgabe neuer Bestand
            }
        }
    }
}
