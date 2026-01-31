package org.akriti.quizapplication.DAO;

import org.akriti.quizapplication.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDAO extends JpaRepository<Question,Integer>
{
    List<Question> findByCategory(@Param("category") String category);





}
