package com.quizzard.model;

import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private int code;
    private List<Question> questions;
    private List<Player> players;
    private boolean started;
    private int joinedCount;

    public Quiz() {
        this.questions = new ArrayList<>();
        this.players = new ArrayList<>();
        this.joinedCount = 0;
        this.started = false;
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }

    public List<Player> getPlayers() { return players; }

    public boolean isStarted() { return started; }
    public void setStarted(boolean started) { this.started = started; }

    public int getJoinedCount() { return joinedCount; }
    public void incrementJoinCount() { this.joinedCount++; }
    
    public void addPlayerSubmission(Player player) {
        this.players.add(player);
    }
}
