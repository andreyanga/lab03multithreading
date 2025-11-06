package ao.co.isptec.aplm.lab03multithreading

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.AsyncTask
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*
import java.net.URL

class Exercise3Activity : AppCompatActivity() {

    private lateinit var etUrl: EditText
    private lateinit var btnDownload: Button
    private lateinit var btnDownloadCoroutine: Button
    private lateinit var tvStatus: TextView
    private lateinit var imageView: ImageView
    private var downloadTask: DownloadTask? = null
    private val coroutineScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex3)

        etUrl = findViewById(R.id.etUrl)
        btnDownload = findViewById(R.id.btnDownload)
        btnDownloadCoroutine = findViewById(R.id.btnDownloadCoroutine)
        tvStatus = findViewById(R.id.tvStatus)
        imageView = findViewById(R.id.imageView)

        // Exemplo de URL para teste:
        etUrl.setText("https://picsum.photos/600/400")

        btnDownload.setOnClickListener {
            val url = etUrl.text.toString().trim()
            if (url.isNotEmpty()) {
                downloadTask?.cancel(true)
                downloadTask = DownloadTask(imageView, tvStatus)
                downloadTask?.execute(url)
            }
        }

        btnDownloadCoroutine.setOnClickListener {
            val url = etUrl.text.toString().trim()
            if (url.isNotEmpty()) {
                tvStatus.text = "Iniciando coroutine..."
                coroutineScope.launch {
                    val bmp = withContext(Dispatchers.IO) {
                        try {
                            val stream = URL(url).openStream()
                            BitmapFactory.decodeStream(stream)
                        } catch (e: Exception) {
                            null
                        }
                    }
                    if (bmp != null) {
                        tvStatus.text = "Concluído (Coroutine)"
                        imageView.setImageBitmap(bmp)
                    } else {
                        tvStatus.text = "Erro no download (Coroutine)"
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        downloadTask?.cancel(true)
        coroutineScope.cancel()
    }

    // AsyncTask (obsoleto mas pedido no PDF)
    private class DownloadTask(
        val imageView: ImageView,
        val statusText: TextView
    ) : AsyncTask<String, String, Bitmap?>() {

        override fun onPreExecute() {
            statusText.text = "Iniciando download..."
        }

        override fun doInBackground(vararg params: String?): Bitmap? {
            val urlStr = params.getOrNull(0) ?: return null
            return try {
                publishProgress("Baixando...")
                val stream = URL(urlStr).openStream()
                BitmapFactory.decodeStream(stream)
            } catch (e: Exception) {
                publishProgress("Erro: ${e.message}")
                null
            }
        }

        override fun onProgressUpdate(vararg values: String?) {
            statusText.text = values.getOrNull(0) ?: "Progresso..."
        }

        override fun onPostExecute(result: Bitmap?) {
            if (result != null) {
                statusText.text = "Download concluído (AsyncTask)"
                imageView.setImageBitmap(result)
            } else {
                statusText.text = "Falha no download (AsyncTask)"
            }
        }
    }
}
