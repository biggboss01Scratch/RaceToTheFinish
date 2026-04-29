package com.biggboss01.racetothefinish.dto;

public class CreateContestResponse {
    private String contestId;

    public CreateContestResponse() {
    }

    public CreateContestResponse(String contestId) {
        this.contestId = contestId;
    }

    public String getContestId() {
        return contestId;
    }

    public void setContestId(String contestId) {
        this.contestId = contestId;
    }
}
