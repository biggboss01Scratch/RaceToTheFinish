package com.biggboss01.racetothefinish.dto;

public class ContestEndMessage {
    private String type = "CONTEST_END";
    private String contestId;
    private String winningTeamId;
    private long timestamp;

    public ContestEndMessage() {
    }

    public ContestEndMessage(String contestId, String winningTeamId, long timestamp) {
        this.contestId = contestId;
        this.winningTeamId = winningTeamId;
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContestId() {
        return contestId;
    }

    public void setContestId(String contestId) {
        this.contestId = contestId;
    }

    public String getWinningTeamId() {
        return winningTeamId;
    }

    public void setWinningTeamId(String winningTeamId) {
        this.winningTeamId = winningTeamId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
