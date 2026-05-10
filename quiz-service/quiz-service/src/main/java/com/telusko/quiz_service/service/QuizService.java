package com.telusko.quiz_service.service;


import com.telusko.quiz_service.dao.QuizDao;
import com.telusko.quiz_service.entity.QuestionWrapper;
import com.telusko.quiz_service.entity.Quiz;
import com.telusko.quiz_service.entity.ResponseObject;
import com.telusko.quiz_service.feign.quizInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuizDao quizDao;
    @Autowired
    private quizInterface quizInterface;


    public ResponseEntity<String> createQuiz(String category, int numQ, String title){
        List<Integer> questionList=quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        Quiz q=new Quiz();
        q.setTitle(title);
        q.setQuestionIds(questionList);
        quizDao.save(q);
        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(Integer id){
        Optional<Quiz> q=quizDao.findById(id);
        if(!q.isPresent())return null;
        List<Integer>questionIds=q.get().getQuestionIds();
        ResponseEntity<List<QuestionWrapper>> questions=quizInterface.getQuestionsFromId(questionIds);
        return questions;
    }
    public ResponseEntity<Integer> getScore(Integer id, List<ResponseObject>responses){
        ResponseEntity<Integer>score=quizInterface.getScore(responses);
        return score;
    }

}
