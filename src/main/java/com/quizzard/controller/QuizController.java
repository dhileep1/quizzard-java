package com.quizzard.controller;

import com.quizzard.model.*;
import com.quizzard.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping("/create/")
    public ResponseEntity<?> createQuiz(@RequestBody CreateQuizRequest request) {
        int code = quizService.createQuiz(request.getQuestions());
        Map<String, Integer> response = new HashMap<>();
        response.put("code", code);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/join-quiz/")
    public ResponseEntity<?> joinQuiz(@RequestBody Map<String, Integer> request) {
        int code = request.getOrDefault("client_code", 0);
        if (quizService.joinQuiz(code)) {
            Map<String, String> response = new HashMap<>();
            response.put("status", "ok");
            return ResponseEntity.ok(response);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "invalid code");
            return ResponseEntity.badRequest().body(error);
        }
    }

    @PostMapping("/start-quiz/")
    public ResponseEntity<?> startQuiz(@RequestBody Map<String, Boolean> request) {
        quizService.startQuiz();
        Map<String, String> response = new HashMap<>();
        response.put("status", "started");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/data/")
    public ResponseEntity<?> getQuizData() {
        if (!quizService.isQuizStarted()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "not started");
            return ResponseEntity.badRequest().body(error);
        }
        
        Map<String, Object> dataObj = new HashMap<>();
        dataObj.put("questions", quizService.getQuizQuestions());
        
        Map<String, Object> response = new HashMap<>();
        response.put("data", dataObj);
        
        return ResponseEntity.ok(response);
    }

    @GetMapping(value = {"/refresh", "/count"})
    public ResponseEntity<?> getPlayerCount() {
        int count = quizService.getJoinedCount();
        Map<String, Integer> response = new HashMap<>();
        response.put("people", count);
        response.put("count", count);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/submit/")
    public ResponseEntity<?> submitScore(@RequestBody Player player) {
        quizService.submitScore(player);
        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/leaderboard/")
    public ResponseEntity<List<Player>> getLeaderboard() {
        return ResponseEntity.ok(quizService.getLeaderboard());
    }
}
