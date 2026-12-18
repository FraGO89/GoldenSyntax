class Kunde(name: String, passwort: String, alter: Int, val zahlungsart: String) :
    Konto(name, passwort, alter) {

    // Ein Listeneintrag entspricht einem Stück.
    val warenkorb = mutableListOf<Produkt>()

    // Der Getter berechnet die Summe bei jedem Zugriff neu.
    val gesamtCent: Long
        get() = warenkorb.sumOf { it.preisCent.toLong() }

    fun einlegen(produkt: Produkt) {
        val anzahl = warenkorb.count { it == produkt }
        if (anzahl >= produkt.bestand) {
            println("Keine weiteren Exemplare verfügbar.")
            return
        }
        warenkorb.add(produkt)
        zeigeKorb()
    }

    fun zeigeKorb() {
        println("Warenkorb von $name | Zahlung per $zahlungsart")
        if (warenkorb.isEmpty()) println("Dein Warenkorb ist leer.")
        for (produkt in warenkorb) println("- ${produkt.name}")
        println("Gesamt: ${euro(gesamtCent)}")
    }

    fun bewerten(produkt: Produkt, sterne: Int, text: String) {
        produkt.rezensionen.add("$name ($sterne/5): $text")
    }
}
