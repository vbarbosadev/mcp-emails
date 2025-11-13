package com.agents.apiemails.domain;

import java.util.UUID;

public record ResponseEmailDTO (
        UUID emailId,
        String body
) {
}
