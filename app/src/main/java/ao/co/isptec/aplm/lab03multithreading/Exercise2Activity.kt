package ao.co.isptec.aplm.lab03multithreading

import android.os.*
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Exercise2Activity : AppCompatActivity(), Handler.Callback {

    private lateinit var handler: Handler
    private var running = false
    private var workerThread: Thread? = null
    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ex2)

        handler = Handler(Looper.getMainLooper(), this)

        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnStop = findViewById<Button>(R.id.btnStop)

        btnStart.setOnClickListener {
            if (!running) {
                running = true
                counter = 0
                workerThread = Thread {
                    try {
                        while (running) {
                            counter++
                            val msg = handler.obtainMessage()
                            msg.obj = "Contador: $counter"
                            handler.sendMessage(msg)
                            Thread.sleep(1000)
                        }
                    } catch (e: InterruptedException) {
                        // interrompido
                    }
                }.apply { start() }
            }
        }

        btnStop.setOnClickListener {
            running = false
            workerThread?.interrupt()
        }
    }

    override fun handleMessage(msg: Message): Boolean {
        val textStatus = findViewById<TextView>(R.id.textStatus)
        textStatus.text = msg.obj.toString()
        return true
    }

    override fun onDestroy() {
        running = false
        workerThread?.interrupt()
        super.onDestroy()
    }
}
