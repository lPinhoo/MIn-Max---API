package com.pinhoo.MinMaxQuest.repositories;

import com.pinhoo.MinMaxQuest.domain.Register;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RegisterRepository extends JpaRepository<Register, UUID> {
}
