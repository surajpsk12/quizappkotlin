package com.surajvanshsv.quizappkotlin.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.surajvanshsv.quizappkotlin.model.QuestionsList
import com.surajvanshsv.quizappkotlin.repository.QuizRepository

class QuizViewModel : ViewModel() {
     var repository : QuizRepository = QuizRepository()
    lateinit var questionLiveData : LiveData<QuestionsList>

    init {
        questionLiveData = repository.getQuestionsFromAPI()
    }

    fun getQuestionsFromLiveData()  : LiveData<QuestionsList>{
        return questionLiveData
    }

}