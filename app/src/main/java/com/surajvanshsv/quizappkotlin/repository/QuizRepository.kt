package com.surajvanshsv.quizappkotlin.repository

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.surajvanshsv.quizappkotlin.model.QuestionsList
import com.surajvanshsv.quizappkotlin.retrofit.QuestionsAPI
import com.surajvanshsv.quizappkotlin.retrofit.RetrofitInstance
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuizRepository {

    private val questionsAPI: QuestionsAPI =
        RetrofitInstance().getRetrofitInstance().create(QuestionsAPI::class.java)

    fun getQuestionsFromAPI(): LiveData<QuestionsList> {
        val data = MutableLiveData<QuestionsList>()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = questionsAPI.getQuestions()

                if (response.isSuccessful) {
                    response.body()?.let { questionList ->
                        data.postValue(questionList)
                        Log.i("TAGY", "Fetched: $questionList")
                    } ?: Log.e("TAGY", "Response body is null")
                } else {
                    Log.e("TAGY", "Error code: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("TAGY", "Exception: ${e.message}")
            }
        }

        return data
    }
}
