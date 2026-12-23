package com.pinhoo.MinMaxQuest.repositories;

import com.pinhoo.MinMaxQuest.domain.Absense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AbsenseRepository extends JpaRepository<Absense, UUID> {
}
