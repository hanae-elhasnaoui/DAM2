package com.example.evalhanae.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// a cambiar
@Database(entities = [Empresa::class, Usuario::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    // a cambiar
    abstract fun getEmpresaDao(): EmpresaDao
    abstract fun getUsuarioDao(): UsuarioDao

    companion object {
        @Volatile private var instance: AppDatabase? = null
        private val LOCK = Any()
        operator fun invoke(context: Context) =
            instance ?: synchronized(LOCK) {
                instance ?: buildDatabase(context).also { instance = it }
            }
        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "db").build()
    }
}