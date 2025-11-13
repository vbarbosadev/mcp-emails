package com.agents.apiemails;

import com.agents.apiemails.domain.Email;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface EmailRepository extends CrudRepository<Email, UUID> {
}
