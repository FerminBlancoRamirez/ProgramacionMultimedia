package com.example.a19cardview


/*
    TODO

    -¿PARA QUE SIRVE Y POR QUE SE CREA? -> Centraliza y provee la lista de datos de la aplicacion. Se crea para separar los datos de la logica visual, evitando llenar la pantalla principal de codigo de relleno.

    -PARTES CLAVE -> La lista dinamica "items", el bloque "init" el cual carga los datos al instanciar la clase y el metodo "obtenerListaAnimes()".

    -EJEMPLO SENCILLO -> Es como un almacen de una tienda; la pantalla le pide el inventario antes de colocarlo en los estantes.
 */

class DataRepository { // * Declara la clase que actua como fuente de datos
    var items: MutableList<Anime?> // ? Declara la variable que contendra la lista MODIFICABLE de animes

    init { // ? Bloque constructor que se ejecuta automaticamente en cuanto se inicia "DataRepository"

        items = ArrayList<Anime?>() // ? Crea una lista vacia en memoria

        // ? Crea 5 instancias de "Anime" con su imagen, titulo y visita y las guarda dentro de la lista "items"
        items.add(Anime(R.drawable.angel, "Angel Beats", 230))
        items.add(Anime(R.drawable.death, "Death Note", 456))
        items.add(Anime(R.drawable.fate, "Fate Stay Night", 342))
        items.add(Anime(R.drawable.nhk, "Welcome to the NHK", 645))
        items.add(Anime(R.drawable.suzumiya, "Suzumiya Haruhi", 459))

        /*

        ! Ejemplo de acceso
            for(Anime anime: items) {
                System.out.println(anime.getNombre() + " - " + anime.getVisitas());
            }
    */
    }

    // ? Metodo publico que entrega la lista cargada a quien la pida
    fun obtenerListaAnimes(): MutableList<Anime?> {
        return items
    }
}
