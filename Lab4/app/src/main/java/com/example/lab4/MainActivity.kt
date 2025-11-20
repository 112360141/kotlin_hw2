package com.example.lab4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1. 使用 lateinit 延遲初始化 View 變數
    private lateinit var btnChoice: Button
    private lateinit var tvMeal: TextView

    // Step1：宣告 ActivityResultLauncher。
    private val startForResult = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result: ActivityResult ->
        // 2. 使用 if (result.data != null) 進行安全檢查，並使用 let 簡化取值
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.let { intent ->
                // 3. 安全地取得字串，使用 Elvis Operator (?:) 提供預設值 (雖然在此處不一定必要，但更健壯)
                val drink = intent.getStringExtra("drink") ?: "未選擇"
                val sugar = intent.getStringExtra("sugar") ?: "未選擇"
                val ice = intent.getStringExtra("ice") ?: "未選擇"

                // Step14：設定 tvMeal 的文字 (使用 String Template 保持不變)
                tvMeal.text = "飲料：$drink\n\n甜度：$sugar\n\n冰塊：$ice"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 4. 初始化 View 變數
        btnChoice = findViewById(R.id.btnChoice)
        tvMeal = findViewById(R.id.tvMeal) // 在此處初始化 tvMeal，可以在 startForResult 中直接使用

        btnChoice.setOnClickListener {
            val intent = Intent(this, SecActivity::class.java)
            startForResult.launch(intent)
        }
    }
}