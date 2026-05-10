    package com.telusko.question_service.controller;


    import com.netflix.discovery.converters.Auto;
    import com.telusko.question_service.entity.Question;
    import com.telusko.question_service.entity.QuestionWrapper;
    import com.telusko.question_service.entity.ResponseObject;
    import com.telusko.question_service.service.QuestionService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.core.env.Environment;

    import java.util.List;

    @RestController
    @RequestMapping("/question")
    public class QuestionController {
        @Autowired
        private QuestionService questionService;
        @Autowired
       private Environment environment;

        @GetMapping("/allQuestion")
        public List<Question> getAllQuestion() {
            return questionService.getAllQ();
            //        return "Hi, initial testing";
        }

        @GetMapping("/category/{category}")
        public List<Question> getAllQbyCategory(@PathVariable String category) {
            return questionService.getAllQbyCategory(category);
        }

        @PostMapping("/add")
        public ResponseEntity<?> createEntry(@RequestBody Question question) {
            return new ResponseEntity<>(questionService.createEntry(question), HttpStatus.CREATED);
        }

        @PutMapping("/update/{id}")
        public ResponseEntity<?> updateEntry(@PathVariable Integer id,@RequestBody Question q) {
            boolean flag = questionService.updateEntry(id,q);
            if (!flag) {
                return new ResponseEntity<>("Updating failed, the reason can be anything", HttpStatus.EXPECTATION_FAILED);
            }
            return new ResponseEntity<>(q, HttpStatus.OK);
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<?> deleteEntry(@PathVariable Integer id){
            boolean flag=questionService.deleteEntry(id);
            if(!flag){
                return new ResponseEntity<>("Unable to delete user, reason could be anything", HttpStatus.EXPECTATION_FAILED);
            }
            return new ResponseEntity<>("Successfully deleted User with the given Id", HttpStatus.OK);
        }
        @GetMapping("/generate")
        public ResponseEntity<List<Integer>> getQuestionsForQuiz(@RequestParam String category, @RequestParam Integer numQ){
            return questionService.getQuestionsForQuiz(category,numQ);
        }

        @PostMapping("/getQuestions")
        public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer>questionIds){
            System.out.println(environment.getProperty("local.server.port"));
            return questionService.getQuestionsFromId(questionIds);
        }
        @PostMapping("/getScore")
        public ResponseEntity<Integer> getScore(@RequestBody List<ResponseObject>responses){
            return questionService.getScore(responses);

        }

    }
