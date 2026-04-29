package com.biggboss01.racetothefinish.model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import com.biggboss01.racetothefinish.model.Team;

public class Contest {

    private String id;
    private double endX;
    private double endY;
    private volatile boolean ended = false;
    private String winningTeamId;
    private Long endTime;

    // teams map: teamId -> Team
    private final Map<String, Team> teams = new ConcurrentHashMap<>();

    // per-contest lock for synchronization
    public final Object lock = new Object();

    public Contest() {
    }

    public Contest(String id, double endX, double endY) {
        this.id = id;
        this.endX = endX;
        this.endY = endY;
    }

    // getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getEndX() {
        return endX;
    }

    public void setEndX(double endX) {
        this.endX = endX;
    }

    public double getEndY() {
        return endY;
    }

    public void setEndY(double endY) {
        this.endY = endY;
    }

    public boolean isEnded() {
        return ended;
    }

    public void setEnded(boolean ended) {
        this.ended = ended;
    }

    public String getWinningTeamId() {
        return winningTeamId;
    }

    public void setWinningTeamId(String winningTeamId) {
        this.winningTeamId = winningTeamId;
    }

    public Long getEndTime() {
        return endTime;
    }

    public void setEndTime(Long endTime) {
        this.endTime = endTime;
    }

    public Map<String, Team> getTeams() {
        return teams;
    }

}
