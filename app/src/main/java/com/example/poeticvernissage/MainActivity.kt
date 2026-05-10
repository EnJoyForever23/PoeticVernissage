package com.example.poeticvernissage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnTestMatch).setOnClickListener {
            startActivity(Intent(this, MatchSilentTestActivity::class.java))
        }
        findViewById<Button>(R.id.btnTestArtist).setOnClickListener {
            startTest(2)
        }
        findViewById<Button>(R.id.btnTestPoet).setOnClickListener {
            startTest(3)
        }

        // ссылка уже кликабельна через autoLink="web"
        // дополнительно можно установить текст ссылки из ресурсов (уже сделано в XML)
    }

    private fun startTest(type: Int) {
        val intent = Intent(this, TestActivity::class.java)
        intent.putExtra("TEST_TYPE", type)
        startActivity(intent)
    }
}