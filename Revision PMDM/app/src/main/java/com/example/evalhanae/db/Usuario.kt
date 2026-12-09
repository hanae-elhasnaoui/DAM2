package com.example.evalhanae.db
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

// CAMBIAR: nombre de tabla; usar exactamente el mismo en todas las consultas SQL.
@Entity(tableName = "t_usuarios", indices = [Index(value = ["login"], unique = true)])
// CAMBIAR: nombre de clase y referencias en DAO y AppDatabase.
data class Usuario(
    // FIJO: autogenerar ID si lo pide; si usas Long, cambiar también FK, DAO e Intent.
    @PrimaryKey(autoGenerate = true) var id: Int = 0,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var login: String,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var password: String,
    // CAMBIAR: campo, tipo y valor por defecto según enunciado; revisar DAO y constructor.
    var nombre: String
)