class Kamera(name: String, preisCent: Int, bestand: Int, val objektiv: String) :
    Produkt(name, preisCent, bestand) {
    override val kategorie = "Elektronik"
    override val art = "Kamera"
    override fun details() = "Objektiv: $objektiv"
}
