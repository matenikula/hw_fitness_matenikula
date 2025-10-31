package hu.nitrowise.hwfitness.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import hu.nitrowise.hwfitness.model.DailyActivity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository for accessing {@link DailyActivity} entities.
 */
@Repository
public interface DailyActivityRepository extends JpaRepository<DailyActivity, Long> {

    // Range query for last-week summary (indexable by day)
    List<DailyActivity> findByDayBetween(LocalDate start, LocalDate end);

    // Aggregations done by the database (avoid pulling all rows)
    @Query("SELECT MIN(d.steps) FROM DailyActivity d")
    Optional<Integer> findMinSteps();

    @Query("SELECT MAX(d.steps) FROM DailyActivity d")
    Optional<Integer> findMaxSteps();

    @Query("SELECT AVG(d.steps) FROM DailyActivity d")
    Optional<Double> findAvgSteps();
}
