package com.rutz.quizapp.dao;

import com.rutz.quizapp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizDao  extends JpaRepository<Quiz,Integer> {
}
