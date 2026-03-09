package com.ikun.controller;

import com.ikun.service.QuizService;
import com.ikun.util.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/quiz")
public class quizController {

    @Autowired
    private QuizService quizService;

    @RequestMapping("/getQuiz/{type}")
    public Result getQuiz(@PathVariable String type) {
        return quizService.getQuiz(type);
    }
    @RequestMapping("/addWrongQuiz/{quizId}")
    public Result addWrongQuiz(@PathVariable  Integer quizId, @RequestHeader String token) {
        log.info("addWrongQuiz");
        return quizService.addWrongQuiz(quizId, token);
    }
    @RequestMapping("/removeWrongQuiz/{quizId}")
    public Result removeWrongQuiz(@PathVariable Integer quizId,@RequestHeader String token) {
        return quizService.removeWrongQuiz(quizId, token);
    }

    @RequestMapping("/getWrongQuiz/{type}")
    public Result getWrongQuiz(@PathVariable String type, @RequestHeader String token) {
        return quizService.getWrongQuiz(type, token);
    }
}
