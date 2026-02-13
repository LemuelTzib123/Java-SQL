package com.example.model;
import java.time.LocalDate;

public class Workout {

    private int id;
    private int userId;
    private String exerciseName;
    private int sets;
    private int reps;
    private double weight;
    private LocalDate workoutDate;

    public Workout() {}

    public Workout(int id, int userId, String exerciseName,
                   int sets, int reps, double weight, LocalDate workoutDate) {
        this.id = id;
        this.userId = userId;
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.workoutDate = workoutDate;
    }

    public Workout(int userId, String exerciseName, int sets, int reps, double weight) {
        this(0, userId, exerciseName, sets, reps, weight, LocalDate.now());
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }

    public int getSets() { return sets; }
    public void setSets(int sets) { this.sets = sets; }

    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public LocalDate getWorkoutDate() { return workoutDate; }
    public void setWorkoutDate(LocalDate workoutDate) { this.workoutDate = workoutDate; }

    @Override
    public String toString() {
        return "Workout{" +
                "id=" + id +
                ", userId=" + userId +
                ", exerciseName='" + exerciseName + '\'' +
                ", sets=" + sets +
                ", reps=" + reps +
                ", weight=" + weight +
                ", workoutDate=" + workoutDate +
                '}';
    }
}
