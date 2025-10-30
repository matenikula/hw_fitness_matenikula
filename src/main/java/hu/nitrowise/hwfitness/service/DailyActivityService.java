package hu.nitrowise.hwfitness.service;

import java.util.List;

import hu.nitrowise.hwfitness.dto.DailyActivityDto;
import hu.nitrowise.hwfitness.dto.LastWeekSummaryDto;
import hu.nitrowise.hwfitness.dto.SummaryDto;

/**
 * Service layer for managing daily activities.
 */
public interface DailyActivityService {

    /**
     * Generate random daily activities for the given number of past days.
     * <p>
     * - Clears all existing records from the database.<br>
     * - Fills only ~70% of the past days randomly.<br>
     * - Each generated record contains:<br>
     * &nbsp;&nbsp;- a date<br>
     * &nbsp;&nbsp;- a random number of steps between 500–15000, biased towards ~7500<br>
     * &nbsp;&nbsp;- calories burned, calculated as {@code steps × multiplier},
     * where multiplier is randomly chosen between 0.04 and 0.05.<br>
     * - Persist the generated records into the database and return them.<br>
     * - The returned list must be sorted by date, newest (freshest) first.
     *
     * @param days number of past days to consider (e.g. 30 means last 30 days)
     * @return list of generated {@link DailyActivityDto}, sorted by date descending
     */
    List<DailyActivityDto> generate(int days);

    /**
     * Calculate the median steps and calories from the last 7 calendar days.
     * <p>
     * - If no data is available, return 0 (or null).<br>
     * - Median calculation via {@code StatsUtils.median()} utility method.<br>
     *
     * @return a {@link LastWeekSummaryDto} containing the median steps and calories
     */
    LastWeekSummaryDto getLastWeekSummary();

    /**
     * Calculate summary statistics (min, max, average steps) for all records.
     *
     * @return a {@link SummaryDto} containing min, max, and average steps
     */
    SummaryDto getSummary();
}
