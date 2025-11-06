package ao.co.isptec.aplm.lab03multithreading

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.io.File

class FileExplorerActivity : AppCompatActivity() {

    private val filename = "dados_lab03.txt"

    private lateinit var etText: EditText
    private lateinit var tvResult: TextView

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            // handle result (we'll check permissions before operations)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_file_explorer)

        etText = findViewById(R.id.etText)
        tvResult = findViewById(R.id.tvResult)

        findViewById<Button>(R.id.btnWriteInternal).setOnClickListener {
            val text = etText.text.toString()
            openFileOutput(filename, Context.MODE_PRIVATE).use {
                it.write(text.toByteArray())
            }
            tvResult.text = "Gravado em armazenamento interno: $filename"
        }

        findViewById<Button>(R.id.btnReadInternal).setOnClickListener {
            val content = try {
                openFileInput(filename).bufferedReader().use { it.readText() }
            } catch (e: Exception) {
                "Erro: ${e.message}"
            }
            tvResult.text = "Lido (interno): $content"
            etText.setText(content)
        }

        findViewById<Button>(R.id.btnWriteExternal).setOnClickListener {
            if (isExternalWritable()) {
                ensurePermission()
                val externalDir = getExternalFilesDir(null)
                val file = File(externalDir, filename)
                file.writeText(etText.text.toString())
                tvResult.text = "Gravado em: ${file.absolutePath}"
            } else {
                tvResult.text = "External storage não disponível"
            }
        }

        findViewById<Button>(R.id.btnReadExternal).setOnClickListener {
            ensurePermission()
            val externalDir = getExternalFilesDir(null)
            val file = File(externalDir, filename)
            val content = if (file.exists()) file.readText() else "Ficheiro não encontrado"
            tvResult.text = "Lido (external): $content"
            etText.setText(content)
        }
    }

    private fun ensurePermission() {
        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
            // para APIs <=28 pedimos WRITE_EXTERNAL_STORAGE (legacy)
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            }
        }
    }

    private fun isExternalWritable(): Boolean {
        return Environment.getExternalStorageState() == Environment.MEDIA_MOUNTED
    }
}
