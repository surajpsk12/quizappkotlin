package com.surajvanshsv.quizappkotlin.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.surajvanshsv.quizappkotlin.R
import com.surajvanshsv.quizappkotlin.databinding.ActivityMainBinding
import com.surajvanshsv.quizappkotlin.model.Question
import com.surajvanshsv.quizappkotlin.model.QuestionsList
import com.surajvanshsv.quizappkotlin.viewmodel.QuizViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.Dispatcher

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var quizViewModel: QuizViewModel
    lateinit var questionsList: List<Question>

    companion object {
        var result = 0
        var totalQuestions = 0

    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        binding = DataBindingUtil.setContentView(this,R.layout.activity_main)

        // reseting the quiz
        result = 0
        totalQuestions = 0

        // getting the response
        quizViewModel = ViewModelProvider(this)
            .get(QuizViewModel::class.java)

        // displaying the first question
        GlobalScope.launch(Dispatchers.Main){
            quizViewModel.getQuestionsFromLiveData().observe(this@MainActivity, Observer {
                if(it.size > 0){
                    questionsList = it
                    binding.apply {
                        txtQuestion.text = questionsList!![0].question
                        radio1.text = questionsList!![0].option1
                        radio2.text = questionsList!![0].option2
                        radio3.text = questionsList!![0].option3
                        radio4.text = questionsList!![0].option4


                    }
                }
            })
        }


        //adding functionality to next BTN
        var i = 1
         binding.apply {
             btnNext.setOnClickListener({
                 val selectedOption = radioGroup?.checkedRadioButtonId
                 if (selectedOption != -1){
                     val radbutton = findViewById<View>(selectedOption!!) as RadioButton
                     questionsList.let {
                         if (i<it.size!!){
                             //getting number of questions
                             totalQuestions = it.size

                             // check if it is correct
                             if(radbutton.text.toString().equals(it[i-1].correct_option)){
                                 result++
                                 txtResult?.text = "Correct Answer : $result"
                             }

                             // Displaying the next question
                             txtQuestion.text = "Question ${i+1} : " + it[i].question
                             radio1.text = it[i].option1
                             radio2.text = it[i].option2
                             radio3.text = it[i].option3
                             radio4.text = it[i].option4


                             // checking if it is last question
                             if(i == it.size!!.minus(1)){
                                 btnNext.text = "FINISH"
                             }

                             radioGroup?.clearCheck()
                             i++

                         }else {
                             if (radbutton.text.toString().equals(it[i-1].correct_option)){
                                 result++
                                 txtResult?.text = "Correct Answer : $result"
                             } else{

                             }

                             val intent = Intent(this@MainActivity, ResultActivity::class.java)
                             startActivity(intent)
                             finish()

                            }
                     }
                 } else {


                     Toast.makeText(this@MainActivity,"please select one option ", Toast.LENGTH_LONG).show()
                 }
             })

         }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}