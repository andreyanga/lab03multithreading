package ao.co.isptec.aplm.lab03multithreading

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "lab03.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE notes (id INTEGER PRIMARY KEY AUTOINCREMENT, text TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS notes")
        onCreate(db)
    }

    fun insertNote(text: String) {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("text", text)
        db.insert("notes", null, cv)
    }

    fun listNotes(): List<String> {
        val res = mutableListOf<String>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT id, text FROM notes", null)
        cursor.use {
            while (it.moveToNext()) {
                val id = it.getInt(0)
                val text = it.getString(1)
                res.add("$id: $text")
            }
        }
        return res
    }
}
