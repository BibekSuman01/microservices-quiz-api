package com.quiz.service;


import java.util.List;

import com.quiz.entity.Quiz;

public interface QuizService {

	Quiz addQuiz(Quiz quiz);
	List<Quiz> findAll();
	Quiz findById(Long id);
	//Quiz getQuiz(Long id);
	
	
}
