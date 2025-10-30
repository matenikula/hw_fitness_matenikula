package hu.nitrowise.hwfitness.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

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
        // TODO: fix the implementation according to the specification
        List<DailyActivity> existing = repository.findAll();
        for (DailyActivity activity : existing) {
            repository.delete(activity);
        }

        List<DailyActivity> activities = new ArrayList<>();
        for (int i = 0; i < days; i++) {
            LocalDate date = LocalDate.now().minusDays(i);
            int steps = random.nextInt(500, 15001);
            int calories = (int) Math.round(steps * random.nextDouble(0.04, 0.05));

            DailyActivity activity = new DailyActivity();
            activity.setDay(date);
            activity.setSteps(steps);
            activities.add(activity);
        }

        repository.saveAll(activities);
        return mapper.toDtoList(activities);
    }

    @Override
    public LastWeekSummaryDto getLastWeekSummary() {
        // TODO: implement the method
        return new LastWeekSummaryDto(0.0, 0.0);
    }

    @Override
    public SummaryDto getSummary() {
        // TODO: implement the method
        return new SummaryDto(0, 0, 0.0);
    }
}
