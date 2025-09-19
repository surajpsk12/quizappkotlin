package com.surajvanshsv.quizappkotlin.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.surajvanshsv.quizappkotlin.R
import com.surajvanshsv.quizappkotlin.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //    setContentView(R.layout.activity_result)



        binding = DataBindingUtil.setContentView(this,R.layout.activity_result)
        binding.txtAnswer.text = "Your Score is : "+ MainActivity.result
        binding.btnBack.setOnClickListener {
            var intent = Intent(this@ResultActivity , MainActivity::class.java)
            startActivity(intent)
        }







        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}