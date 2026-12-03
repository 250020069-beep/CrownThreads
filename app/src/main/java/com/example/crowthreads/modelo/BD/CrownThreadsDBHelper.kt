package com.example.crowthreads.modelo.BD

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.crowthreads.modelo.entity.Atuendo

class CrownThreadsDBHelper(context: Context?) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase) {
        val createOutfitsTable = "CREATE TABLE " + TABLE_OUTFITS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOMBRE_DISENO + " TEXT NOT NULL, " +
                COL_PERSONAJE + " TEXT NOT NULL, " +
                COL_VESTIDO + " INTEGER DEFAULT 0, " +
                COL_ZAPATILLAS + " INTEGER DEFAULT 0, " +
                COL_SOMBRERO + " INTEGER DEFAULT 0, " +
                COL_ARETES + " INTEGER DEFAULT 0, " +
                COL_PELO + " INTEGER DEFAULT 0)"
        db.execSQL(createOutfitsTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUTFITS)
        onCreate(db)
    }

    fun guardarAtuendo(atuendo: Atuendo): Long {
        val db = this.getWritableDatabase()
        val values = ContentValues()
        values.put(COL_NOMBRE_DISENO, atuendo.nombreDiseno)
        values.put(COL_PERSONAJE, atuendo.personaje)
        values.put(COL_VESTIDO, atuendo.vestidoId)
        values.put(COL_ZAPATILLAS, atuendo.zapatillasId)
        values.put(COL_SOMBRERO, atuendo.sombreroId)
        values.put(COL_ARETES, atuendo.aretesId)
        values.put(COL_PELO, atuendo.peloId)

        val resultado = db.insert(TABLE_OUTFITS, null, values)
        db.close()
        return resultado
    }

    fun obtenerTodosLosAtuendos(): MutableList<Atuendo?> {
        val lista: MutableList<Atuendo?> = ArrayList<Atuendo?>()
        val db = this.getReadableDatabase()
        val cursor =
            db.rawQuery("SELECT * FROM " + TABLE_OUTFITS + " ORDER BY " + COL_ID + " DESC", null)

        if (cursor != null) {
            while (cursor.moveToNext()) {
                val a = Atuendo(
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE_DISENO)),
                    cursor.getString(cursor.getColumnIndexOrThrow(COL_PERSONAJE)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_VESTIDO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ZAPATILLAS)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_SOMBRERO)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_ARETES)),
                    cursor.getInt(cursor.getColumnIndexOrThrow(COL_PELO))
                )
                lista.add(a)
            }
            cursor.close()
        }
        db.close()
        return lista
    }

    fun eliminarAtuendo(id: Int): Int {
        val db = this.getWritableDatabase()
        val filas = db.delete(TABLE_OUTFITS, COL_ID + " = ?", arrayOf<String>(id.toString()))
        db.close()
        return filas
    }

    companion object {
        private const val DATABASE_NAME = "CrownThreads.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_OUTFITS: String = "atuendos_guardados"
        const val COL_ID: String = "id"
        const val COL_NOMBRE_DISENO: String = "nombre_diseno"
        const val COL_PERSONAJE: String = "personaje"
        const val COL_VESTIDO: String = "vestido_id"
        const val COL_ZAPATILLAS: String = "zapatillas_id"
        const val COL_SOMBRERO: String = "sombrero_id"
        const val COL_ARETES: String = "aretes_id"
        const val COL_PELO: String = "pelo_id"
    }
}