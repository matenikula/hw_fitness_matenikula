package hu.nitrowise.hwfitness.util;

import java.util.random.RandomGenerator;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

/**
 * Convenient wrapper around RandomGenerator with easy-to-use methods.
 */
@Service
@RequiredArgsConstructor
public class RandomService {

    private final RandomGenerator randomGenerator;

    /**
     * Returns the next random double between 0.0 (inclusive) and 1.0 (exclusive).
     * <p>
     * This is equivalent to calling {@code Math.random()} but uses the configured
     * random generator for consistency across the application.
     *
     * @return random double value in range [0.0, 1.0)
     */
    public double nextDouble() {
        return randomGenerator.nextDouble();
    }

    /**
     * Returns the next random integer between 0 (inclusive) and the specified bound (exclusive).
     * <p>
     * For example, {@code nextInt(10)} returns values from 0 to 9.
     *
     * @param bound the upper bound (exclusive), must be positive
     * @return random integer in range [0, bound)
     * @throws IllegalArgumentException if bound is not positive
     */
    public int nextInt(int bound) {
        return randomGenerator.nextInt(bound);
    }

    /**
     * Returns the next random integer between min (inclusive) and max (exclusive).
     * <p>
     * For example, {@code nextInt(5, 10)} returns values from 5 to 9.
     *
     * @param min the lower bound (inclusive)
     * @param max the upper bound (exclusive), must be greater than min
     * @return random integer in range [min, max)
     * @throws IllegalArgumentException if max is not greater than min
     */
    public int nextInt(int min, int max) {
        return randomGenerator.nextInt(min, max);
    }

    /**
     * Returns the next random double between 0.0 (inclusive) and the specified bound (exclusive).
     * <p>
     * For example, {@code nextDouble(10.0)} returns values from 0.0 to just under 10.0.
     *
     * @param bound the upper bound (exclusive), must be positive
     * @return random double in range [0.0, bound)
     * @throws IllegalArgumentException if bound is not positive
     */
    public double nextDouble(double bound) {
        return randomGenerator.nextDouble(bound);
    }

    /**
     * Returns the next random double between min (inclusive) and max (exclusive).
     * <p>
     * For example, {@code nextDouble(5.0, 10.0)} returns values from 5.0 to just under 10.0.
     *
     * @param min the lower bound (inclusive)
     * @param max the upper bound (exclusive), must be greater than min
     * @return random double in range [min, max)
     * @throws IllegalArgumentException if max is not greater than min
     */
    public double nextDouble(double min, double max) {
        return randomGenerator.nextDouble(min, max);
    }

    /**
     * Returns a random boolean value based on the given probability.
     * <p>
     * The probability parameter determines the chance of returning {@code true}.
     * For example:
     * <ul>
     * <li>{@code nextBoolean(0.75)} returns {@code true} with 75% probability and {@code false} with 25% probability</li>
     * <li>{@code nextBoolean(0.0)} always returns {@code false}</li>
     * <li>{@code nextBoolean(1.0)} always returns {@code true}</li>
     * </ul>
     *
     * @param probability the probability of returning {@code true}, must be between 0.0 and 1.0 (inclusive)
     * @return {@code true} with the specified probability, {@code false} otherwise
     * @throws IllegalArgumentException if probability is not between 0.0 and 1.0 (inclusive)
     */
    public boolean nextBoolean(double probability) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("Probability must be between 0.0 and 1.0 (inclusive), got: " + probability);
        }
        return randomGenerator.nextDouble() < probability;
    }

    /**
     * Returns the next pseudorandom, Gaussian (normally) distributed double value
     * with mean of 0.0 and standard deviation of 1.0.
     *
     * <p>
     * The values returned follow the standard normal distribution:
     * most generated values are close to 0.0, while values further from
     * zero occur less frequently according to the bell curve. This makes it
     * useful for generating natural-looking random variations around a mean,
     * such as biased activity data or measurement noise.
     * <p>
     *
     * @return a random double value following a standard normal distribution
     *         (mean 0.0, standard deviation 1.0)
     */
    public double nextGaussian() {
        return randomGenerator.nextGaussian();
    }
}
