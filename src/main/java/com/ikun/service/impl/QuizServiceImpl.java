package com.ikun.service.impl;

import com.ikun.mapper.QuizMapper;
import com.ikun.pojo.Quiz;
import com.ikun.service.QuizService;
import com.ikun.util.JwtHelper;
import com.ikun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
public class QuizServiceImpl implements QuizService {

    @Autowired
    private QuizMapper quizMapper;
    @Autowired
    private JwtHelper jwtHelper;


    @Override
    public Result getQuiz(String type) {
        ArrayList<Quiz> quizs = quizMapper.RandGetQuiz(type);
        return Result.success(quizs);
    }

    @Override
    @Transactional
    public Result addWrongQuiz(Integer quizId, String token) {
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            return Result.error("登录超时,请先登录");
        }

        int userId = jwtHelper.getUserId(token).intValue();
        if(quizMapper.getWrongQuizOne(quizId, userId)){
            return Result.error("已添加");
        }
        quizMapper.addWrongQuiz(quizId, userId);
        return Result.success();
    }

    @Override
    public Result removeWrongQuiz(Integer quizId, String token) {
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            return Result.error("登录超时,请先登录");
        }

        int userId = jwtHelper.getUserId(token).intValue();

        if(!quizMapper.getWrongQuizOne(quizId, userId)){
            return Result.error("已移除");
        }

        quizMapper.removeWrongQuiz(quizId, userId);
        return Result.success();
    }

    @Override
    public Result getWrongQuiz(String type, String token) {
        boolean expiration = jwtHelper.isExpiration(token);
        if(expiration){
            return Result.error("登录超时,请先登录");
        }

        int userId = jwtHelper.getUserId(token).intValue();

        ArrayList<Quiz> quizs = quizMapper.getWrongQuiz(type, userId);
        return Result.success(quizs);
    }
}
