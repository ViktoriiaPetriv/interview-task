package org.proj.interviewtask.repositories;

import org.proj.interviewtask.models.Grass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrassRepository extends JpaRepository<Grass, Long> {
    @Query("SELECT g FROM Grass g WHERE g.eatenByCow IS NULL AND g.eatenByGoat IS NULL")
    List<Grass> findUnconsumedGrass();
}
