package com.example.nutsayhi // Kiểm tra xem dòng này có giống của bạn không

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Khai báo biến và tìm View theo ID đã đặt ở XML
        val txtLoiChao = findViewById<TextView>(R.id.tv_hien_thi)
        val nutBam = findViewById<Button>(R.id.btn_bam_vao_day)

        // 2. Thiết lập hành động khi nhấn nút
        nutBam.setOnClickListener {
            // Đổi chữ "Hello" thành tên của bạn
            // Dùng \n để xuống dòng nếu tên dài
            txtLoiChao.text = "I'm \n Nguyen Phuc Vinh Hien"
        }
    }
}