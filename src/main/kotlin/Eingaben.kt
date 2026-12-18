fun text(frage: String): String {
    while (true) {
        print("$frage: ")
        val antwort = readlnOrNull()?.trim() ?: kotlin.system.exitProcess(0)
        if (antwort.isNotEmpty()) return antwort
        println("Bitte etwas eingeben.")
    }
}

fun zahl(frage: String, bereich: IntRange): Int {
    while (true) {
        val wert = text(frage).toIntOrNull()
        if (wert != null && wert in bereich) return wert
        println("Bitte eine ganze Zahl von ${bereich.first} bis ${bereich.last} eingeben.")
    }
}

// Cent als ganze Zahlen vermeiden Rundungsfehler.
fun euro(cent: Long): String {
    val rest = (cent % 100).toString().padStart(2, '0')
    return "${cent / 100},$rest €"
}

fun neuesProdukt(): Produkt {
    println("1 Roman | 2 Lehrbuch | 3 Kopfhörer | 4 Kamera")
    val typ = zahl("Typ", 1..4)
    val name = text("Produktname")
    val preis = zahl("Preis in Cent (1290 für 12,90 €)", 1..Int.MAX_VALUE)
    val bestand = zahl("Bestand", 0..Int.MAX_VALUE)
    return when (typ) {
        1 -> Roman(name, preis, bestand, text("Genre"))
        2 -> Lehrbuch(name, preis, bestand, text("Fach"))
        3 -> Kopfhoerer(name, preis, bestand, text("Bauform"))
        else -> Kamera(name, preis, bestand, text("Objektiv"))
    }
}
