package com.pinhoo.MinMaxQuest.repositories;

import com.pinhoo.MinMaxQuest.domain.Classroom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClassroomRepository extends JpaRepository<Classroom, UUID> {
}
