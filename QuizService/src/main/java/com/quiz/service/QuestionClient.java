package com.quiz.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.quiz.entity.Question;

@FeignClient(name = "QUESTION-SERVICE", url = "http://localhost:8001")
public interface QuestionClient {

	 @GetMapping("/question/quiz/{quizId}")
	    List<Question> getQuestionsOfQuiz(@PathVariable Long quizId);
}
