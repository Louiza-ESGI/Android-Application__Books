package com.example.myapplication

class BookModel(
    val id : String = "book0",
    val name: String = "Sept ans après - Guillaume Musso",
    val summary : String = "Après un divorce houleux et traumatisant, chacun avait bien pris soin de reconstruire sa vie le plus loin possible de l'autre, mais lorsque leur fils disparaît, ils n'ont plus d'autre choix que de collaborer et d'unir leurs forces retrouvant malgré eux une intimité qu'ils avaient tout fait pour oublier.",
    val genre : String = "Thriller",
    var rating : String = "3.5/5",
    var thoughts : String = "I LOVED IT",
    var imgUrl : String = "https://www.guillaumemusso.com/sites/default/files/images/livres/guillaume-musso_7-ans-apres.jpg",
    var liked : Boolean = false,
)