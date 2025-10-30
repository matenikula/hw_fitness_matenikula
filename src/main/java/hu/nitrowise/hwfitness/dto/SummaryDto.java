package hu.nitrowise.hwfitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO representing summary statistics across all records.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SummaryDto {
    private Integer minSteps;
    private Integer maxSteps;
    private Double avgSteps;
}
