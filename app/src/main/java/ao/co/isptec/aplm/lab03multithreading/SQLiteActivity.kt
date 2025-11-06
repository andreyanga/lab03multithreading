// Exemplo: SQLiteActivity.kt
package ao.co.isptec.aplm.lab03multithreading

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SQLiteActivity : AppCompatActivity() {

    private lateinit var db: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sqlite)

        db = DBHelper(this)

        val etNote = findViewById<EditText>(R.id.etNote)
        val btnInsert = findViewById<Button>(R.id.btnInsert)
        val btnList = findViewById<Button>(R.id.btnList)
        val tvNotes = findViewById<TextView>(R.id.tvNotes)

        btnInsert.setOnClickListener {
            val text = etNote.text.toString()
            if (text.isNotBlank()) {
                db.insertNote(text)
                etNote.text.clear()
                tvNotes.text = "Inserido."
            }
        }

        btnList.setOnClickListener {
            val list = db.listNotes()
            tvNotes.text = list.joinToString("\n")
        }
    }
}
