package com.telusko.quiz_service.controller;

import com.telusko.quiz_service.entity.QuestionWrapper;
import com.telusko.quiz_service.entity.ResponseObject;
import com.telusko.quiz_service.entity.quizDTO;
import com.telusko.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {
@Autowired
private QuizService quizService;

@PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestBody quizDTO quizDTO){
        return quizService.createQuiz(quizDTO.getCategory(), quizDTO.getNumQ(), quizDTO.getTitle());
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id){
    return quizService.getQuestionsFromId(id);
    }
    @PostMapping("/submit/{id}")
    public ResponseEntity<?> sendAnswer(@PathVariable Integer id, @RequestBody List<ResponseObject>responses){
    return quizService.getScore(id,responses);
    }
}
