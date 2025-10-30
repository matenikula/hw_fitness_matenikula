package hu.nitrowise.hwfitness.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import hu.nitrowise.hwfitness.util.StatsUtils;
import org.springframework.stereotype.Service;

import hu.nitrowise.hwfitness.dto.DailyActivityDto;
import hu.nitrowise.hwfitness.dto.LastWeekSummaryDto;
import hu.nitrowise.hwfitness.dto.SummaryDto;
import hu.nitrowise.hwfitness.mapper.DailyActivityMapper;
import hu.nitrowise.hwfitness.model.DailyActivity;
import hu.nitrowise.hwfitness.repository.DailyActivityRepository;
import hu.nitrowise.hwfitness.util.RandomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class DailyActivityServiceImpl implements DailyActivityService {

    private final RandomService random;
    private final DailyActivityRepository repository;
    private final DailyActivityMapper mapper;

    @Override
    public List<DailyActivityDto> generate(int days) {
        repository.deleteAll();

        List<DailyActivity> activities = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            if (random.nextBoolean(0.7)) {
                LocalDate date = LocalDate.now().minusDays(i);

                int steps = (int) Math.round(7500 + random.nextGaussian() * 3000);
                steps = Math.clamp(steps, 500, 15000);

                double multiplier = random.nextDouble(0.04, 0.05);
                int calories = (int) Math.round(steps * multiplier);

                DailyActivity activity = new DailyActivity();
                activity.setDay(date);
                activity.setSteps(steps);
                activity.setCalories(calories);
                activities.add(activity);
            }
        }

        repository.saveAll(activities);
        activities.sort((a, b) -> b.getDay().compareTo(a.getDay()));
        return mapper.toDtoList(activities);
    }

    @Override
    public LastWeekSummaryDto getLastWeekSummary() {
        LocalDate today = LocalDate.now();
        LocalDate weekAgo = today.minusDays(6);

        List<DailyActivity> all = repository.findAll();

        List<DailyActivity> lastWeek = all.stream()
                .filter(a -> !a.getDay().isBefore(weekAgo) && !a.getDay().isAfter(today))
                .toList();

        if (lastWeek.isEmpty()) {
            return new LastWeekSummaryDto(0.0, 0.0);
        }

        List<Double> stepValues = lastWeek.stream()
                .map(a -> a.getSteps().doubleValue())
                .toList();

        List<Double> calorieValues = lastWeek.stream()
                .map(a -> a.getCalories().doubleValue())
                .toList();

        double medianSteps = StatsUtils.median(stepValues);
        double medianCalories = StatsUtils.median(calorieValues);

        return new LastWeekSummaryDto(medianSteps, medianCalories);
    }

    @Override
    public SummaryDto getSummary() {
        List<DailyActivity> all = repository.findAll();

        if (all.isEmpty()) {
            return new SummaryDto(0, 0, 0.0);
        }

        int minSteps = all.stream()
                .mapToInt(DailyActivity::getSteps)
                .min()
                .orElse(0);

        int maxSteps = all.stream()
                .mapToInt(DailyActivity::getSteps)
                .max()
                .orElse(0);

        double avgSteps = all.stream()
                .mapToInt(DailyActivity::getSteps)
                .average()
                .orElse(0.0);

        return new SummaryDto(minSteps, maxSteps, avgSteps);
    }
}
