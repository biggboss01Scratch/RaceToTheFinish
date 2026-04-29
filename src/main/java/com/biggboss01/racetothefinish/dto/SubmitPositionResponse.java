package com.biggboss01.racetothefinish.dto;

public class SubmitPositionResponse {
    private String status;
    private String winningTeamId;

    public SubmitPositionResponse() {
    }

    public SubmitPositionResponse(String status) {
        this.status = status;
    }

    public SubmitPositionResponse(String status, String winningTeamId) {
        this.status = status;
        this.winningTeamId = winningTeamId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getWinningTeamId() {
        return winningTeamId;
    }

    public void setWinningTeamId(String winningTeamId) {
        this.winningTeamId = winningTeamId;
    }
}
