package com.biggboss01.racetothefinish.service;

import com.biggboss01.racetothefinish.dto.ContestEndMessage;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final SimpMessagingTemplate messagingTemplate;

    public NotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void sendContestEnd(String contestId, String winningTeamId, long timestamp) {
        ContestEndMessage msg = new ContestEndMessage(contestId, winningTeamId, timestamp);
        String destination = "/topic/contest/" + contestId;
        try {
            messagingTemplate.convertAndSend(destination, msg);
        } catch (Exception e) {
            // log but don't rethrow to avoid affecting caller
            System.err.println("Failed to send WebSocket message: " + e.getMessage());
        }
    }
}
