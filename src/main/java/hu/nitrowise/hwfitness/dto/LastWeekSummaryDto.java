package hu.nitrowise.hwfitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO representing last week median statistics.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LastWeekSummaryDto {
    private Double medianSteps;
    private Double medianCalories;
}
