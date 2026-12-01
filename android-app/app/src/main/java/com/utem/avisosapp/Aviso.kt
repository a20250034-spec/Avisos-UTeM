package com.utem.avisosapp

/** Un aviso tal como lo devuelve Django en /api/avisos/ */
data class Aviso(
    val id: Int,
    val titulo: String,
    val mensaje: String,
    val fecha: String
)
