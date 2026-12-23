package com.pinhoo.MinMaxQuest.repositories;

import com.pinhoo.MinMaxQuest.domain.Score;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ScoreRepository extends JpaRepository<Score, UUID> {
}
