package com.health.fitness.lab4_1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.health.fitness.HealthIndexScore;
public class HealthIndexScoreBVTTest {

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
        HealthIndexScore score = new HealthIndexScore(0, 70, 15);
        assertEquals(0, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(6, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC003() {
        HealthIndexScore score = new HealthIndexScore(1, 70, 15);
        assertEquals(0, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(6, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC004() {
        HealthIndexScore score = new HealthIndexScore(99, 70, 15);
        assertEquals(5, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC005() {
        HealthIndexScore score = new HealthIndexScore(100, 70, 15);
        assertEquals(5, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC006() {
        HealthIndexScore score = new HealthIndexScore(45, 40, 15);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(5, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC007() {
        HealthIndexScore score = new HealthIndexScore(45, 41, 15);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(5, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC008() {
        HealthIndexScore score = new HealthIndexScore(45, 219, 15);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(1, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC009() {
        HealthIndexScore score = new HealthIndexScore(45, 220, 15);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(1, score.calculateRhrScore());
        assertEquals(3, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC010() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 0);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(1, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC011() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 1);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(1, score.calculateHrrScore());
        assertEquals(7, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC012() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 29);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(5, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }

    @Test
    void TC013() {
        HealthIndexScore score = new HealthIndexScore(45, 70, 30);
        assertEquals(3, score.calculateVo2MaxScore());
        assertEquals(3, score.calculateRhrScore());
        assertEquals(5, score.calculateHrrScore());
        assertEquals(11, score.getTotalScore());
        assertEquals(HealthIndexScore.FitnessLevel.STANDARD, score.getFitnessLevel());
    }
}
