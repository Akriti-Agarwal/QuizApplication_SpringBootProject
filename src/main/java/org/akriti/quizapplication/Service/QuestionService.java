package org.akriti.quizapplication.Service;

import org.akriti.quizapplication.DAO.QuestionDAO;
import org.akriti.quizapplication.Model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService
{
    @Autowired
    QuestionDAO qd;

    public ResponseEntity<List<Question>> getallQuestions()
    {
        try{
            return new ResponseEntity<>(qd.findAll(), HttpStatus.OK);
        }catch(Exception ex)
        {
            ex.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(),HttpStatus.NOT_FOUND);
    }

    public List<Question> getQuestionsByCategory(@PathVariable String category)
    {
        return qd.findByCategory(category);
    }

    public ResponseEntity<String> addQuestion(Question quest)
    {
        qd.save(quest);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }

}
