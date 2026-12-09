package com.example.evalhanae.db

import androidx.room.*

@Dao
// CAMBIAR: nombre del DAO; registrar el mismo en AppDatabase.
interface UsuarioDao {
    // Insertar, modificar y eliminar
    // FIJO: insertar; IGNORE solo evita conflictos de unicidad, no errores de FK.
    @Insert
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun insertar(elemento: Usuario): Long

    // FIJO: insertar; IGNORE solo evita conflictos de unicidad, no errores de FK.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun insertarPrueba(elemento: Usuario): Long

    // FIJO: Room usa la clave primaria del objeto.
    @Update
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun actualizar(elemento: Usuario)

    // FIJO: Room usa la clave primaria del objeto.
    @Delete
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun eliminar(elemento: Usuario)

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun obtenerTodos(): List<Usuario>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios WHERE id = :id")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscarPorId(id: Int): Usuario?

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios WHERE login LIKE '%' || :texto || '%'")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscar(texto: String): List<Usuario>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios ORDER BY login ASC")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun ordenar(): List<Usuario>

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT COUNT(*) FROM t_usuarios")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun contar(): Int

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios WHERE login = :valor")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun buscarPorLogin(valor: String): Usuario?

    // CAMBIAR: tabla y columnas según Entity; cada :parametro debe coincidir con el parámetro Kotlin.
    @Query("SELECT * FROM t_usuarios WHERE login = :log AND password = :psd")
    // ATENCIÓN: adaptar tipo Entity/ID y retorno; ? si puede no existir; List si devuelve varios.
    suspend fun iniciarSesion(log: String, psd: String): Usuario?
}