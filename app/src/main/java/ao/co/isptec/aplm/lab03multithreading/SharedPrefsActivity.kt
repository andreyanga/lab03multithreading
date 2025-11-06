package ao.co.isptec.aplm.lab03multithreading

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SharedPrefsActivity : AppCompatActivity() {

    private val PREFS = "lab03_prefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shared_prefs)

        val etKey = findViewById<EditText>(R.id.etKey)
        val etValue = findViewById<EditText>(R.id.etValue)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnLoad = findViewById<Button>(R.id.btnLoad)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnSave.setOnClickListener {
            val k = etKey.text.toString()
            val v = etValue.text.toString()
            val prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            prefs.edit().putString(k, v).apply()
            tvResult.text = "Salvo: $k -> $v"
        }

        btnLoad.setOnClickListener {
            val k = etKey.text.toString()
            val prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            val v = prefs.getString(k, "N/A")
            tvResult.text = "Carregado: $k -> $v"
        }
    }
}
