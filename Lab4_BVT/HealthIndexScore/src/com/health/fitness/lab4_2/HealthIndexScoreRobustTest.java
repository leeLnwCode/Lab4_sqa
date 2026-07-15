package com.health.fitness.lab4_2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import com.health.fitness.HealthIndexScore;

public class HealthIndexScoreRobustTest {

    @Test
    void TC001() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 15);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(9, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC002() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(-1, 70, 15);
        });
    }

    @Test
    void TC003() {
        HealthIndexScore score = new HealthIndexScore(0, 70, 15);
        assertEquals(0, score.calculateVo2MaxScore());
        assertEquals(6, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC004() {
        HealthIndexScore score = new HealthIndexScore(1, 70, 15);
        assertEquals(0, score.calculateVo2MaxScore());
        assertEquals(6, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC005() {
        HealthIndexScore score = new HealthIndexScore(99, 70, 15);
        assertEquals(5, score.calculateVo2MaxScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC006() {
        HealthIndexScore score = new HealthIndexScore(100, 70, 15);
        assertEquals(5, score.calculateVo2MaxScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC007() {
        HealthIndexScore score = new HealthIndexScore(101, 70, 15);
        assertEquals(5, score.calculateVo2MaxScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC008() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(45, 39, 15);
        });
    }

    @Test
    void TC009() {
        HealthIndexScore score = new HealthIndexScore(45, 40, 15);
        assertEquals(5, score.calculateRhrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC010() {
        HealthIndexScore score = new HealthIndexScore(45, 41, 15);
        assertEquals(5, score.calculateRhrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC011() {
        HealthIndexScore score = new HealthIndexScore(45, 219, 15);
        assertEquals(1, score.calculateRhrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC012() {
        HealthIndexScore score = new HealthIndexScore(45, 220, 15);
        assertEquals(1, score.calculateRhrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC013() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(45, 221, 15);
        });
    }

    @Test
    void TC014() {
        assertThrows(IllegalArgumentException.class, () -> {
            new HealthIndexScore(45, 70, -1);
        });
    }

    @Test
    void TC015() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 0);
        assertEquals(1, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC016() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 1);
        assertEquals(1, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC017() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 29);
        assertEquals(5, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC018() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 30);
        assertEquals(5, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC019() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 31);
        assertEquals(5, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }
}
