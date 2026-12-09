package com.example.evalhanae.db

import androidx.room.*

// CAMBIAR: campos y restricciones según el enunciado
@Entity(
    // CAMBIAR: nombre de tabla; usar exactamente el mismo en todas las consultas SQL.
    tableName = "t_empresa",
    // CAMBIAR: columnas del índice; unique=true solo para campos que no admiten duplicados.
    indices = [Index(value = ["nombre"], unique = true)]
)
// CAMBIAR: nombre de clase y referencias en DAO y AppDatabase.
data class Empresa(
    // FIJO: autogenerar ID si lo pide; si usas Long, cambiar también FK, DAO e Intent.
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var nombre: String,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var direccion: String,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var telefono: String,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var web: String
)
