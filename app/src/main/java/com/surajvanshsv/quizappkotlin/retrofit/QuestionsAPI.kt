package com.surajvanshsv.quizappkotlin.retrofit

import com.surajvanshsv.quizappkotlin.model.QuestionsList
import retrofit2.Response
import retrofit2.http.GET

interface QuestionsAPI {

    @GET("questionsapi.php")
     suspend fun getQuestions() : Response<QuestionsList>
}