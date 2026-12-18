// Für die lokale Übung. Bitte nur erfundene Passwörter benutzen.
abstract class Konto(val name: String, private val passwort: String, val alter: Int) {
    fun darfEinloggen(eingabe: String): Boolean {
        return alter >= 12 && passwort == eingabe
    }
}
