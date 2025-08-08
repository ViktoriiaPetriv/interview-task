package org.proj.interviewtask.repositories;

import org.proj.interviewtask.models.Goat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GoatRepository extends JpaRepository<Goat, Long> {
    boolean existsByName(String name);
    Optional<Goat> findByName(String name);
}
