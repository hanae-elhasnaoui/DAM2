package com.example.evalhanae.db

import androidx.room.*

@Dao
// CAMBIAR: nombre del DAO; registrar el mismo en AppDatabase.
interface EmpresaDao {
    // Insertar, modificar y eliminar
    // FIJO: insertar; IGNORE solo evita conflictos de unicidad, no errores de FK.
    @Insert
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun insertar(elemento: Empresa): Long

    // FIJO: insertar; IGNORE solo evita conflictos de unicidad, no errores de FK.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun insertarPrueba(elemento: Empresa): Long

    // FIJO: Room usa la clave primaria del objeto.
    @Update
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun actualizar(elemento: Empresa)

    // FIJO: Room usa la clave primaria del objeto.
    @Delete
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun eliminar(elemento: Empresa)

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_empresa")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun obtenerTodos(): List<Empresa>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_empresa WHERE id = :id")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscarPorId(id: Int): Empresa?

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_empresa WHERE nombre LIKE '%' || :texto || '%'")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscar(texto: String): List<Empresa>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_empresa ORDER BY nombre ASC")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun ordenar(): List<Empresa>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT COUNT(*) FROM t_empresa")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun contar(): Int

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_empresa WHERE nombre = :valor")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscarPorNombre(valor: String): Empresa?
}