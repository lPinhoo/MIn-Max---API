package com.pinhoo.MinMaxQuest.repositories;

import com.pinhoo.MinMaxQuest.domain.Grade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GradeRepository extends JpaRepository<Grade, UUID> {
}
