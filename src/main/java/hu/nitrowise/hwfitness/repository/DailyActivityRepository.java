package hu.nitrowise.hwfitness.repository;

import hu.nitrowise.hwfitness.dto.SummaryDto;
import hu.nitrowise.hwfitness.model.DailyActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository for accessing {@link DailyActivity} entities.
 */
@Repository
public interface DailyActivityRepository extends JpaRepository<DailyActivity, Long> {

    // Range query for last-week summary (indexable by day)
    List<DailyActivity> findByDayBetween(LocalDate start, LocalDate end);

    @Query("""
            SELECT new hu.nitrowise.hwfitness.dto.SummaryDto(
                COALESCE(MIN(d.steps), 0),
                COALESCE(MAX(d.steps), 0),
                AVG(d.steps)
            )
            FROM DailyActivity d
            """)
    SummaryDto getSummary();
}
