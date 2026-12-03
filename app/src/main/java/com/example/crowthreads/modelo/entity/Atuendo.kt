package com.example.crowthreads.modelo.entity

class Atuendo {
    var id: Int = 0
    var nombreDiseno: String? = null
    var personaje: String? = null
    var vestidoId: Int = 0
    var zapatillasId: Int = 0
    var sombreroId: Int = 0
    var aretesId: Int = 0
    var peloId: Int = 0

    constructor()

    constructor(
        id: Int, nombreDiseno: String?, personaje: String?, vestidoId: Int,
        zapatillasId: Int, sombreroId: Int, aretesId: Int, peloId: Int
    ) {
        this.id = id
        this.nombreDiseno = nombreDiseno
        this.personaje = personaje
        this.vestidoId = vestidoId
        this.zapatillasId = zapatillasId
        this.sombreroId = sombreroId
        this.aretesId = aretesId
        this.peloId = peloId
    }
}