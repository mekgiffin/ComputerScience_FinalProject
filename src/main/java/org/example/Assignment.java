package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    private static int nextId = 0;


    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.valueOf(nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average grade on an assignment
     * @return the average grade on an assignment
     */
    public double calcAssignmentAvg() {
        if (scores.isEmpty()) {
            return 0;
        }
        double sum = 0;
        int countingValidIterations = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                countingValidIterations++;
            }
        }
        return countingValidIterations == 0 ? 0 : sum / countingValidIterations;
    }

    /**
     * fills the scores list with random numbers
     */
    void generateRandomScore() {
        Random random = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int randomValue = random.nextInt(0,11);
            int randomScore = 0;

            if (randomValue == 0) {
                randomScore = random.nextInt(0, 60);
            } else if (randomValue <= 2) {
                randomScore = random.nextInt(60, 70);
            } else if (randomValue <= 4) {
                randomScore = random.nextInt(70, 80);
            } else if (randomValue <= 8) {
                randomScore = random.nextInt(80, 90);
            } else {
                randomScore = random.nextInt(90, 101);
            }
            scores.set(i, randomScore);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "weight=" + weight +
                ", assignmentName='" + assignmentName + '\'' +
                ", assignmentId='" + assignmentId + '\'' +
                '}';
    }
}
