package org.proj.interviewtask.repositories;

import org.proj.interviewtask.models.Lion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LionRepository extends JpaRepository<Lion, Long> {
    boolean existsByName(String name);
    Optional<Lion> findByName(String name);
}
