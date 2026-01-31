package org.akriti.quizapplication.Service;

import org.akriti.quizapplication.DAO.QuestionDAO;
import org.akriti.quizapplication.DAO.QuizDAO;
import org.akriti.quizapplication.Model.Question;
import org.akriti.quizapplication.Model.QuestionWrapper;
import org.akriti.quizapplication.Model.Quiz;
import org.akriti.quizapplication.Model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class QuizService {
    @Autowired
    QuizDAO qzd;
    @Autowired
    QuestionDAO qd;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        List<Question> questions = qzd.findRandomQuestionByCategory(category, numQ);
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        qzd.save(quiz);
        return new ResponseEntity<>("succes", HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
        Optional<Quiz> quiz = qzd.findById(id);
        List<Question> questionsfromDB = quiz.get().getQuestions();
        List<QuestionWrapper> questionsforUsers = new ArrayList<>();
        for (Question q : questionsfromDB) {
            QuestionWrapper qw = new QuestionWrapper(q.getQuestionTitle(), q.getId(), q.getOption1(), q.getOption2(), q.getOption3());
            questionsforUsers.add(qw);
        }
        return new ResponseEntity<>(questionsforUsers, HttpStatus.OK);

    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        // 1. Fetch the quiz to make sure it exists
        Quiz quiz = qzd.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found with id " + id));

        // 2. Collect all question IDs from submitted responses
        List<Integer> questionIds = responses.stream()
                .map(Response::getId)
                .toList();

        // 3. Fetch the actual questions from DB using QuestionDAO
        List<Question> questionsFromDB = qd.findAllById(questionIds);

        // 4. Build a map: questionId -> correctAnswer
        Map<Integer, String> correctAnswers = questionsFromDB.stream()
                .collect(Collectors.toMap(
                        Question::getId,                     // key = question ID
                        q -> q.getAnswer().trim().toLowerCase() // value = correct answer
                ));

        // 5. Compare submitted answers with correct answers
        int right = 0;
        for (Response response : responses) {
            String correct = correctAnswers.get(response.getId());
            if (correct != null &&
                    correct.equals(response.getResponses().trim().toLowerCase())) {
                right++;
            }
        }

        // 6. Return the total correct answers
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}

