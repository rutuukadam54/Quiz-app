package com.rutz.quizapp.service;

import com.rutz.quizapp.model.Question;
import com.rutz.quizapp.dao.QuestionDao;
import com.rutz.quizapp.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;

    @Autowired
    private QuestionRepo questionRepo;

   public ResponseEntity<List<Question>> getAllQuestions(){
       try {
           return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
       }catch (Exception e){
           e.printStackTrace();
       }
       return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionDao.save(question);
            return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);

        }catch (Exception e) {
            // Log the actual error
            System.out.println("Error while adding question: " + e.getMessage());

            return new ResponseEntity<>("Failed to add question", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    public ResponseEntity<String> deleteQuestion(int id) {
        try {

            if (!questionDao.existsById(id)) {
                return new ResponseEntity<>("Question not found", HttpStatus.NOT_FOUND);
            }

        questionDao.deleteById(id);
        return new ResponseEntity<>("Question deleted successfully", HttpStatus.OK);
        }catch (Exception e) {
            System.out.println("Error while deleting question: " + e.getMessage());
            return new ResponseEntity<>("Failed to delete question", HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    public ResponseEntity<String> updateQuestion(int id, Question updatedQuestion) {
       try {
           Question existing = questionRepo.findById(id).orElse(null);
           if (existing == null) {
               return new ResponseEntity<>("Question not found", HttpStatus.NOT_FOUND);
           }


           // Update fields
           existing.setQuestion(updatedQuestion.getQuestion());
           existing.setOption1(updatedQuestion.getOption1());
           existing.setOption2(updatedQuestion.getOption2());
           existing.setOption3(updatedQuestion.getOption3());
           existing.setOption4(updatedQuestion.getOption4());
           existing.setCorrectOption(updatedQuestion.getCorrectOption());
           existing.setCorrectAnswer(updatedQuestion.getCorrectAnswer());

           questionRepo.save(existing);

           return new ResponseEntity<>("Question updated successfully", HttpStatus.OK);

       }catch (Exception e) {
           System.out.println("Error updating question: " + e.getMessage());
           return new ResponseEntity<>("Failed to update question", HttpStatus.INTERNAL_SERVER_ERROR);
       }

    }
}
