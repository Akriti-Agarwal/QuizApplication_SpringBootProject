package org.akriti.quizapplication.DAO;

import org.akriti.quizapplication.Model.Question;
import org.akriti.quizapplication.Model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuizDAO extends JpaRepository<Quiz, Integer>
{
    Optional<Quiz> findById(int id);
    @Query
            (value= "SELECT q FROM Question q Where q.category=:category ORDER BY RAND() LIMIT :numQ")
    List<Question> findRandomQuestionByCategory(String category, int numQ);


}
