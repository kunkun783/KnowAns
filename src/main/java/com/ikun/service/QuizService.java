package com.ikun.service;

import com.ikun.util.Result;



public interface QuizService {
    Result getQuiz(String type);

    Result addWrongQuiz(Integer quizId, String token);

    Result removeWrongQuiz(Integer quizId, String token);

    Result getWrongQuiz(String type, String token);
}
