// Alle vier Produkttypen erben diese gemeinsamen Eigenschaften.
abstract class Produkt(val name: String, val preisCent: Int, var bestand: Int) {
    abstract val kategorie: String
    abstract val art: String
    abstract fun details(): String

    val rezensionen = mutableListOf<String>()

    fun anzeigen(id: Int) {
        println("#$id | $name | ${euro(preisCent.toLong())} | Bestand: $bestand")
        println("  $kategorie / $art | ${details()}")
        if (rezensionen.isEmpty()) println("  Noch keine Rezension")
        for (text in rezensionen) println("  • $text")
    }
}
