class Betreiber(name: String, passwort: String, alter: Int) :
    Konto(name, passwort, alter) {

    fun hinzufuegen(shop: Shop, produkt: Produkt) {
        shop.aufnehmen(produkt)
    }

    fun loeschen(shop: Shop, id: Int) {
        val produkt = shop.produkte.remove(id) ?: return
        // Gelöschte Produkte verschwinden auch aus bestehenden Warenkörben.
        for (konto in shop.konten) {
            if (konto is Kunde) konto.warenkorb.removeAll { it == produkt }
        }
    }

    fun nachbestellen(produkt: Produkt, menge: Int) {
        produkt.bestand += menge
    }
}
