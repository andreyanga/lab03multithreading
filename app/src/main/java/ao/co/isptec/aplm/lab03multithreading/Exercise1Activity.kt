package ao.co.isptec.aplm.lab03multithreading

import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Exercise1Activity : AppCompatActivity() {
    private var running = false
    private var workerThread: Thread? = null
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex1)

        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnStop = findViewById<Button>(R.id.btnStop)

        btnStart.setOnClickListener {
            if (!running) {
                running = true
                counter = 0
                startCounting()
            }
        }

        btnStop.setOnClickListener {
            running = false
            workerThread?.interrupt()
        }
    }

    private fun startCounting() {
        workerThread = Thread {
            try {
                while (running) {
                    counter++
                    Log.d("THREAD", "Contador: $counter")
                    Thread.sleep(1000)
                }
            } catch (e: InterruptedException) {
                Log.d("THREAD", "Thread interrompida.")
            }
        }.apply { start() }
    }

    override fun onDestroy() {
        running = false
        workerThread?.interrupt()
        super.onDestroy()
    }
}
