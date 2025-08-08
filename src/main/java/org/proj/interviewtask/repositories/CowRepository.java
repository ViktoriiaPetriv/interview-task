package org.proj.interviewtask.repositories;

import org.proj.interviewtask.models.Cow;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CowRepository extends JpaRepository<Cow, Long> {
    boolean existsByName(String name);
    Optional<Cow> findByName(String name);
}
