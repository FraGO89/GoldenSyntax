class Kopfhoerer(name: String, preisCent: Int, bestand: Int, val bauform: String) :
    Produkt(name, preisCent, bestand) {
    override val kategorie = "Elektronik"
    override val art = "Kopfhörer"
    override fun details() = "Bauform: $bauform"
}
