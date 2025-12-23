package id.antasari.p1_helloworldapp2_230104040056

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Menghubungkan komponen UI
        val tvMessage: TextView = findViewById(R.id.tvMessage)
        val btnToggle: Button = findViewById(R.id.btnToggle)

        // Status awal
        var isHalo = true

        // Event klik tombol
        btnToggle.setOnClickListener {
            if (isHalo) {
                tvMessage.text = "Selamat Datang di Perkuliahan Mobile Programming"
                isHalo = false
            } else {
                tvMessage.text = "Halo Husna Norgina"
                isHalo = true
            }
        }
    }
}
