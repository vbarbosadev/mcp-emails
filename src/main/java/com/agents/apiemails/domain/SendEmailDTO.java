package com.agents.apiemails.domain;

public record SendEmailDTO(
        String email,
        String body
) {
}
