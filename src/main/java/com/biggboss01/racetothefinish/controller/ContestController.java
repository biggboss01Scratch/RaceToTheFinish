package com.biggboss01.racetothefinish.controller;

import com.biggboss01.racetothefinish.dto.*;
import com.biggboss01.racetothefinish.model.Contest;
import com.biggboss01.racetothefinish.service.ContestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ContestController {

    private final ContestService contestService;

    public ContestController(ContestService contestService) {
        this.contestService = contestService;
    }

    @PostMapping("/contests")
    public ResponseEntity<CreateContestResponse> createContest(@RequestBody CreateContestRequest req) {
        if (req.getEndX() == null || req.getEndY() == null) {
            return ResponseEntity.badRequest().build();
        }
        String id = contestService.createContest(req.getEndX(), req.getEndY());
        return ResponseEntity.status(HttpStatus.CREATED).body(new CreateContestResponse(id));
    }

    @PostMapping("/contests/{contestId}/teams")
    public ResponseEntity<?> createTeam(@PathVariable String contestId, @RequestBody CreateTeamRequest req) {
        if (req.getTeamId() == null || req.getTeamId().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new ErrorResponse("参数不完整"));
        }
        Contest contest = contestService.getContest(contestId);
        if (contest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("竞赛不存在"));
        }
        boolean ok = contestService.createTeam(contestId, req.getTeamId());
        if (!ok) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse("团队ID已存在"));
        }
        return ResponseEntity.ok(new MessageResponse("团队创建成功"));
    }

    @PostMapping("/contests/{contestId}/positions")
    public ResponseEntity<?> submitPosition(@PathVariable String contestId, @RequestBody SubmitPositionRequest req) {
        if (req.getTeamId() == null || req.getMemberId() == null || req.getX() == null || req.getY() == null) {
            return ResponseEntity.badRequest().body(new ErrorResponse("参数不完整"));
        }
        Contest contest = contestService.getContest(contestId);
        if (contest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("竞赛不存在"));
        }
        SubmitPositionResponse resp = contestService.submitPosition(contestId, req.getTeamId(), req.getMemberId(), req.getX(), req.getY());
        if (resp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("竞赛不存在"));
        }
        if ("team_not_found".equals(resp.getStatus())) {
            return ResponseEntity.badRequest().body(new ErrorResponse("团队不存在"));
        }
        if ("ended".equals(resp.getStatus())) {
            return ResponseEntity.ok(resp);
        }
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/contests/{contestId}/finish")
    public ResponseEntity<?> getFinish(@PathVariable String contestId) {
        Contest contest = contestService.getContest(contestId);
        if (contest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("竞赛不存在"));
        }
        FinishResponse resp = new FinishResponse();
        resp.setEnded(contest.isEnded());
        if (!contest.isEnded()) {
            resp.setEndX(contest.getEndX());
            resp.setEndY(contest.getEndY());
        } else {
            resp.setWinningTeamId(contest.getWinningTeamId());
        }
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/contests/{contestId}/status")
    public ResponseEntity<?> getStatus(@PathVariable String contestId) {
        Contest contest = contestService.getContest(contestId);
        if (contest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("竞赛不存在"));
        }
        StatusResponse resp = new StatusResponse();
        resp.setEnded(contest.isEnded());
        resp.setWinningTeamId(contest.getWinningTeamId());
        return ResponseEntity.ok(resp);
    }
}
