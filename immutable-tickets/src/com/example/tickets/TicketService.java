package com.example.tickets;

import java.util.Arrays;

public class TicketService {

    public IncidentTicket createTicket(String id, String reporterEmail, String title) {
        // Validation now happens inside .build()
        return IncidentTicket.builder()
                .id(id)
                .reporterEmail(reporterEmail)
                .title(title)
                .priority("MEDIUM")
                .source("CLI")
                .customerVisible(false)
                .tags(Arrays.asList("NEW"))
                .build();
    }

    public IncidentTicket escalateToCritical(IncidentTicket t) {
        // Return a NEW instance
        return t.toBuilder()
                .priority("CRITICAL")
                .addTag("ESCALATED")
                .build();
    }

    public IncidentTicket assign(IncidentTicket t, String assigneeEmail) {
        // Return a NEW instance
        return t.toBuilder()
                .assigneeEmail(assigneeEmail)
                .build();
    }
}