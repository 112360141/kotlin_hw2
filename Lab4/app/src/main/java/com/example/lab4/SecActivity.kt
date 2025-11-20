package com.example.lab4

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText // 將 TextView 改為 EditText 更符合輸入用途
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecActivity : AppCompatActivity() {
    // 1. 使用 lateinit 延遲初始化 View 變數，提高 onCreate 內的簡潔度
    private lateinit var edDrink: EditText
    private lateinit var rgSugar: RadioGroup
    private lateinit var rgIce: RadioGroup
    private lateinit var btnSend: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sec)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 2. 初始化 View 變數
        edDrink = findViewById(R.id.edDrink) // 假設 R.id.edDrink 實際上是一個 EditText
        rgSugar = findViewById(R.id.rgSugar)
        rgIce = findViewById(R.id.rgIce)
        btnSend = findViewById(R.id.btnSend)

        btnSend.setOnClickListener {
            // 優化: 將 edDrink 轉為 String 並檢查是否為空
            val drinkName = edDrink.text.toString().trim()

            if (drinkName.isEmpty()) {
                Toast.makeText(this, "請輸入飲料名稱", Toast.LENGTH_SHORT).show()
            } else {
                // 3. 取得 RadioButton 的 Text (使用 ?.let 進行安全調用)
                val selectedSugar = findViewById<android.widget.RadioButton>(rgSugar.checkedRadioButtonId)?.text.toString()
                val selectedIce = findViewById<android.widget.RadioButton>(rgIce.checkedRadioButtonId)?.text.toString()

                // 4. 簡潔的 Bundle 宣告
                val b = bundleOf(
                    "drink" to drinkName,
                    "sugar" to selectedSugar,
                    "ice" to selectedIce
                )

                // 5. 使用 Intent().apply {} 讓程式碼更流暢
                val i = Intent().apply {
                    putExtras(b)
                }

                setResult(RESULT_OK, i)
                finish()
            }
        }
    }
}