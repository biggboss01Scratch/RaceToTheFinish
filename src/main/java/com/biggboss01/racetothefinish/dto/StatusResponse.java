package com.biggboss01.racetothefinish.dto;

public class StatusResponse {
    private boolean ended;
    private String winningTeamId;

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
}
