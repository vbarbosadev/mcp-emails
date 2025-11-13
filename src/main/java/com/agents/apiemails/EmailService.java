package com.agents.apiemails;

import com.agents.apiemails.domain.Email;
import com.agents.apiemails.domain.ResponseEmailDTO;
import com.agents.apiemails.domain.SendEmailDTO;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class EmailService {

    private EmailRepository emailRepository;
    public void setEmailRepository(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    public void save(Email email) {
        emailRepository.save(email);
    }

    @Tool(
            name = "send_email",
            description = "send a email (just a first email) and receive a string with the id(uuid)"
    )
    public String sendEmail(
            @ToolParam(description = "Email its send on that format:" +
                    "email," +
                    "body") SendEmailDTO email) {
        var novoEmail = new Email();
        novoEmail.setEmail(email.email());
        novoEmail.setBody(email.body());
        novoEmail.setId(UUID.randomUUID());
        novoEmail.setThreadId(UUID.randomUUID());
        save(novoEmail);

        return novoEmail.getId().toString();
    }

    @Tool(
            name = "response_email",
            description = "response a old email using a emailId(uuid) how reference"
    )
    public String responseEmail(
            @ToolParam(description = "old email is found and new email is create based on email(contact) and threadId for old email" +
                    "format:" +
                    "emailId," +
                    "body") ResponseEmailDTO email) {
        var lastEmail = emailRepository.findById(email.emailId()).orElse(null);
        if (lastEmail == null) { throw new RuntimeException("Email no encontrado"); }
        var novoEmail = new Email();
        novoEmail.setBody(email.body());
        novoEmail.setThreadId(lastEmail.getThreadId());
        novoEmail.setId(UUID.randomUUID());
        novoEmail.setEmail(lastEmail.getEmail());
        save(novoEmail);

        return novoEmail.getId().toString();
    }





}
