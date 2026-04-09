package com.quizzard.service;

import com.quizzard.model.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class QuizService {

    private Quiz currentQuiz;
    private final Random random = new Random();

    public int createQuiz(List<Question> questions) {
        currentQuiz = new Quiz();
        currentQuiz.setQuestions(questions);
        currentQuiz.setCode(1000 + random.nextInt(9000));
        return currentQuiz.getCode();
    }

    public boolean joinQuiz(int code) {
        if (currentQuiz != null && currentQuiz.getCode() == code) {
            currentQuiz.incrementJoinCount();
            return true;
        }
        return false;
    }

    public void startQuiz() {
        if (currentQuiz != null) {
            currentQuiz.setStarted(true);
        }
    }

    public boolean isQuizStarted() {
        return currentQuiz != null && currentQuiz.isStarted();
    }

    public List<Question> getQuizQuestions() {
        if (currentQuiz != null) {
            return currentQuiz.getQuestions();
        }
        return List.of();
    }

    public int getJoinedCount() {
        return currentQuiz != null ? currentQuiz.getJoinedCount() : 0;
    }

    public void submitScore(Player player) {
        if (currentQuiz != null) {
            currentQuiz.addPlayerSubmission(player);
        }
    }

    public List<Player> getLeaderboard() {
        return currentQuiz != null ? currentQuiz.getPlayers() : List.of();
    }
}
