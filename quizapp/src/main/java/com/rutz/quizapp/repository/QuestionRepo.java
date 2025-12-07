package com.rutz.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rutz.quizapp.model.Question;

public interface QuestionRepo extends JpaRepository<Question, Integer> {

}

