class Roman(name: String, preisCent: Int, bestand: Int, val genre: String) :
    Produkt(name, preisCent, bestand) {
    override val kategorie = "Bücher"
    override val art = "Roman"
    override fun details() = "Genre: $genre"
}
