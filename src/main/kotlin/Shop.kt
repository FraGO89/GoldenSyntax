class Shop {
    // Die ID bleibt gleich, auch wenn die Anzeige neu sortiert wird.
    val produkte = mutableMapOf<Int, Produkt>()
    private var naechsteId = 1
    val konten = mutableListOf<Konto>(
        Kunde("Mia", "Test12", 16, "Rechnung"),
        Betreiber("Alex", "Shop42", 32)
    )

    fun aufnehmen(produkt: Produkt) {
        produkte[naechsteId] = produkt
        naechsteId++
    }

    private fun beispiel(produkt: Produkt, text: String) {
        produkt.rezensionen.add("Mia (Demo): $text")
        aufnehmen(produkt)
    }

    init {
        beispiel(Roman("Nebelinsel", 1290, 5, "Krimi"), "Spannend bis zum Ende.")
        beispiel(Roman("Wolkenstadt", 950, 3, "Fantasy"), "Eine tolle Welt!")
        beispiel(Lehrbuch("Kotlin Schritt für Schritt", 2490, 8, "Informatik"), "Gute Übungen.")
        beispiel(Lehrbuch("Mathe kompakt", 1500, 4, "Mathematik"), "Anschauliche Beispiele.")
        beispiel(Kopfhoerer("Bass Mini", 2990, 2, "In-Ear"), "Praktisch für unterwegs.")
        beispiel(Kopfhoerer("Studio Plus", 6900, 6, "Over-Ear"), "Bequeme Polster.")
        beispiel(Kamera("City Cam", 15900, 1, "35 mm"), "Klein und handlich.")
        beispiel(Kamera("Alpenblick", 29990, 2, "24–70 mm"), "Schöne Landschaftsbilder.")
    }

    fun findeKonto(name: String): Konto? {
        return konten.find { it.name.equals(name, ignoreCase = true) }
    }

    fun anzeigen() {
        val liste = produkte.entries.toList()
        println("1 Alle | 2 Preis aufsteigend | 3 A–Z | 4 Bücher | 5 Elektronik")
        val auswahl = when (zahl("Ansicht", 1..5)) {
            2 -> liste.sortedBy { it.value.preisCent }
            3 -> liste.sortedBy { it.value.name.lowercase() }
            4 -> liste.filter { it.value.kategorie == "Bücher" }
            5 -> liste.filter { it.value.kategorie == "Elektronik" }
            else -> liste
        }
        if (auswahl.isEmpty()) println("Keine passenden Produkte.")
        for ((id, produkt) in auswahl) produkt.anzeigen(id)
    }
}
