package hu.nitrowise.hwfitness.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO representing a single daily activity entry.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyActivityDto {
    private Long id;
    private LocalDate day;
    private Integer steps;
    private Integer calories;
}
