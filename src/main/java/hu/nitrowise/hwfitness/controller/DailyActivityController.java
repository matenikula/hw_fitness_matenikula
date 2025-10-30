package hu.nitrowise.hwfitness.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import hu.nitrowise.hwfitness.dto.DailyActivityDto;
import hu.nitrowise.hwfitness.dto.LastWeekSummaryDto;
import hu.nitrowise.hwfitness.dto.SummaryDto;
import hu.nitrowise.hwfitness.service.DailyActivityService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/daily-activities")
@RequiredArgsConstructor
public class DailyActivityController {

    private final DailyActivityService dailyActivityService;

    @PostMapping("/generate")
    public ResponseEntity<List<DailyActivityDto>> generate(@RequestParam int days) {
        return ResponseEntity.ok(dailyActivityService.generate(days));
    }

    @GetMapping("/summary")
    public ResponseEntity<SummaryDto> getSummary() {
        return ResponseEntity.ok(dailyActivityService.getSummary());
    }

    @GetMapping("/last-week")
    public ResponseEntity<LastWeekSummaryDto> getLastWeekSummary() {
        return ResponseEntity.ok(dailyActivityService.getLastWeekSummary());
    }
}
