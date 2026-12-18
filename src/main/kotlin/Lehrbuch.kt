class Lehrbuch(name: String, preisCent: Int, bestand: Int, val fach: String) :
    Produkt(name, preisCent, bestand) {
    override val kategorie = "Bücher"
    override val art = "Lehrbuch"
    override fun details() = "Fach: $fach"
}
