package org.example;

public final class Main {
    private Main() {}

    public static int minutesUntilGoal(int goalMinutes, int completedMinutes) {
        if (goalMinutes < 0 || completedMinutes < 0) {
            throw new IllegalArgumentException("Minutes cannot be negative");
        }
        return Math.max(0, goalMinutes - completedMinutes);
    }

    public static void main(String[] args) {
        int goal = 300;
        int completed = 185;
        System.out.printf("Study goal: %d min; remaining: %d min%n",
                goal, minutesUntilGoal(goal, completed));
    }
}
