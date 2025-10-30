package hu.nitrowise.hwfitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hu.nitrowise.hwfitness.model.DailyActivity;

/**
 * Repository for accessing {@link DailyActivity} entities.
 */
@Repository
public interface DailyActivityRepository extends JpaRepository<DailyActivity, Long> {
}
