package com.biggboss01.racetothefinish.service;

import com.biggboss01.racetothefinish.dto.SubmitPositionResponse;
import com.biggboss01.racetothefinish.model.Contest;
import com.biggboss01.racetothefinish.model.Team;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ContestService {

    private final Map<String, Contest> contests = new ConcurrentHashMap<>();
    private final NotificationService notificationService;

    public ContestService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public String createContest(double endX, double endY) {
        String id = "contest-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        Contest c = new Contest(id, endX, endY);
        contests.put(id, c);
        return id;
    }

    public Contest getContest(String contestId) {
        return contests.get(contestId);
    }

    public boolean createTeam(String contestId, String teamId) {
        Contest contest = contests.get(contestId);
        if (contest == null) return false;
        synchronized (contest.lock) {
            if (contest.getTeams().containsKey(teamId)) {
                return false;
            }
            Team t = new Team(teamId);
            contest.getTeams().put(teamId, t);
            return true;
        }
    }

    public SubmitPositionResponse submitPosition(String contestId, String teamId, String memberId, double x, double y) {
        Contest contest = contests.get(contestId);
        if (contest == null) return null; // caller interprets as 404

        String winningTeam = null;
        long finishTs = 0L;
        boolean alreadyEnded = false;

        synchronized (contest.lock) {
            if (contest.isEnded()) {
                alreadyEnded = true;
                winningTeam = contest.getWinningTeamId();
            } else {
                Team team = contest.getTeams().get(teamId);
                if (team == null) {
                    return new SubmitPositionResponse("team_not_found", null);
                }
                // check arrival
                double dx = x - contest.getEndX();
                double dy = y - contest.getEndY();
                double dist = Math.hypot(dx, dy);
                boolean arrived = dist < 2.0;
                if (arrived) {
                    boolean added = team.getArrivedMembers().add(memberId);
                    if (added) {
                        // if team now has >=3 arrived members and contest not ended, mark winner
                        if (team.getArrivedMembers().size() >= 3 && !contest.isEnded()) {
                            long now = System.currentTimeMillis();
                            team.setFinishTime(now);
                            contest.setEnded(true);
                            contest.setWinningTeamId(teamId);
                            contest.setEndTime(now);
                            winningTeam = teamId;
                            finishTs = now;
                        }
                    }
                }
            }
        }

        // send notification outside synchronized block
        if (winningTeam != null) {
            notificationService.sendContestEnd(contestId, winningTeam, finishTs == 0L ? System.currentTimeMillis() : finishTs);
            return new SubmitPositionResponse("ended", winningTeam);
        }

        if (alreadyEnded) {
            return new SubmitPositionResponse("ended", winningTeam);
        }

        return new SubmitPositionResponse("ok", null);
    }
}
