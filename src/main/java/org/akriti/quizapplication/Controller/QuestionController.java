package org.akriti.quizapplication.Controller;

import org.akriti.quizapplication.Model.Question;
import org.akriti.quizapplication.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("questions")
public class QuestionController
{
    @Autowired
    QuestionService qs;
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions()
    {
        return qs.getallQuestions();
    }
    @GetMapping("category/{category}")
    public List<Question> getAllQuestionsByCategory(@PathVariable String category)
    {
        return qs.getQuestionsByCategory(category);

    }
    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question quest)
    {
        return qs.addQuestion(quest);
    }
}
