package com.telusko.question_service.service;

import com.telusko.question_service.dao.QuestionDao;
import com.telusko.question_service.entity.Question;
import com.telusko.question_service.entity.QuestionWrapper;
import com.telusko.question_service.entity.ResponseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionDao questionDao;

    public List<Question> getAllQ(){
        List<Question>l=questionDao.findAll();
        return l;

    }
    public List<Question> getAllQbyCategory(String category){
        return questionDao.findByCategory(category);
    }
    public Question createEntry(Question question){

        return questionDao.save(question);
    }
    public boolean updateEntry(Integer id, Question question){
        if (!questionDao.existsById(id)) {
            return false; // record not found
        }
        question.setId(id);   // attach the id from URL
        questionDao.save(question); // Hibernate sees id → UPDATE
        return true;

    }
    public boolean deleteEntry(Integer id){
        Optional<Question>q=questionDao.findById(id);
        if(q.isEmpty())return false;
        questionDao.deleteById(id);
        return true;
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, Integer numQ){
        List<Integer> questions=questionDao.findRandomQuestionsByCategory(category,numQ);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds){
        List<QuestionWrapper>l=new ArrayList<>();
        for(int i=0;i<questionIds.size();i++){
            Optional<Question> q=questionDao.findById(questionIds.get(i));
            QuestionWrapper qw=new QuestionWrapper();
            qw.setId(q.get().getId());
            qw.setQuestionTitle(q.get().getQuestionTitle());
            qw.setOption1(q.get().getOption1());
            qw.setOption2(q.get().getOption2());
            qw.setOption3(q.get().getOption3());
            qw.setOption4(q.get().getOption4());
            l.add(qw);
        }
        return new ResponseEntity<>(l,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<ResponseObject>responses){
        int correct=0;
        for(int i=0;i<responses.size();i++){
            Optional<Question> q=questionDao.findById(responses.get(i).getId());
            if(q.get().getRightAnswer().equals(responses.get(i).getResponse()))
                correct++;
        }
        return new ResponseEntity<>(correct,HttpStatus.OK);
    }

}
