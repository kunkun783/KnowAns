package com.ikun.mapper;

import com.ikun.pojo.Quiz;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;

@Mapper
public interface QuizMapper {

    @Select("select * from questions where 1 = 1")
    ArrayList<Quiz> getQuiz();

    @Select("select * from questions where type = #{type} order by rand() limit 10")
    ArrayList<Quiz> RandGetQuiz(String  type);

    @Insert("insert into wrong_questions(question_id, user_id) values(#{quizId}, #{userId})")
    void addWrongQuiz(Integer quizId, int userId);

    @Delete("delete from wrong_questions where question_id = #{quizId} and user_id = #{userId}")
    void removeWrongQuiz(Integer quizId, int userId);

    @Select("select * from questions where type = #{type} and id in (select question_id from wrong_questions where user_id = #{userId})")
    ArrayList<Quiz> getWrongQuiz(String type, int userId);

    @Select("select count(*) > 0 from wrong_questions where question_id = #{quizId} and user_id = #{userId}")
    boolean getWrongQuizOne(Integer quizId, int userId);
}
