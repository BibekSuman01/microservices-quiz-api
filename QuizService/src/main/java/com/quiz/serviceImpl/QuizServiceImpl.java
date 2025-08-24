package com.quiz.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quiz.entity.Quiz;
import com.quiz.repository.QuizRepository;
import com.quiz.service.QuestionClient;
import com.quiz.service.QuizService;

@Service
public class QuizServiceImpl implements QuizService{

	@Autowired
	private QuizRepository quizRepository;
	
	@Autowired
    private QuestionClient questionClient;
	
	public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
		this.quizRepository = quizRepository;
		this.questionClient = questionClient;
	}

//	public QuizServiceImpl(QuizRepository quizRepository) {
//		this.quizRepository = quizRepository;
//	}

	@Override
	public Quiz addQuiz(Quiz quiz) {
		return quizRepository.save(quiz);
	}

	@Override
	public List<Quiz> findAll() {
		List<Quiz>quizes = quizRepository.findAll();
		List<Quiz>newQuizList = quizes.stream().map(quiz -> {
			quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getId()));
			return quiz;
		}).collect(Collectors.toList());
		return newQuizList;
	}

//	@Override
//	public Quiz getById(Long id) {
//		return quizRepository.findById(id).orElseThrow(()-> new RuntimeException("quiz not found"));
//	}
	
	public Quiz findById(Long id) {
        Quiz quiz = quizRepository.findById(id).orElseThrow();
        quiz.setQuestions(questionClient.getQuestionsOfQuiz(id));
        return quiz;
    }

}

























