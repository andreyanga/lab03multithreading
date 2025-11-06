package ao.co.isptec.aplm.lab03multithreading

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnEx1).setOnClickListener {
            startActivity(Intent(this, Exercise1Activity::class.java))
        }
        findViewById<Button>(R.id.btnEx2).setOnClickListener {
            startActivity(Intent(this, Exercise2Activity::class.java))
        }
        findViewById<Button>(R.id.btnEx3).setOnClickListener {
            startActivity(Intent(this, Exercise3Activity::class.java))
        }
        findViewById<Button>(R.id.btnFiles).setOnClickListener {
            startActivity(Intent(this, FileExplorerActivity::class.java))
        }
        findViewById<Button>(R.id.btnPrefs).setOnClickListener {
            startActivity(Intent(this, SharedPrefsActivity::class.java))
        }
        findViewById<Button>(R.id.btnSqlite).setOnClickListener {
            startActivity(Intent(this, SQLiteActivity::class.java))
        }
    }
}
