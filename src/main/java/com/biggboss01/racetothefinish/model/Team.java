package com.biggboss01.racetothefinish.model;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Team {

    private String id;
    private final Set<String> arrivedMembers = ConcurrentHashMap.newKeySet();
    private Long finishTime;

    public Team() {
    }

    public Team(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Set<String> getArrivedMembers() {
        return arrivedMembers;
    }

    public Long getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(Long finishTime) {
        this.finishTime = finishTime;
    }
}
