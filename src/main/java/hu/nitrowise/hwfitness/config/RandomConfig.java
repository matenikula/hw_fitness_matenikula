package hu.nitrowise.hwfitness.config;

import java.time.Clock;
import java.util.SplittableRandom;
import java.util.random.RandomGenerator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RandomConfig {

    @Bean
    public RandomGenerator randomGenerator() {
        return new SplittableRandom();
    }

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
