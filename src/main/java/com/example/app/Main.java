package com.example.app;

import com.example.dao.WorkoutDao;
import com.example.model.Workout;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final WorkoutDao workoutDao = new WorkoutDao();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Fitness Tracker =====");
            System.out.println("1. Add Workout");
            System.out.println("2. View All Workouts");
            System.out.println("3. Find Workout by ID");
            System.out.println("4. Update Workout Weight");
            System.out.println("5. Delete Workout");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addWorkout();
                    break;
                case 2:
                    viewAllWorkouts();
                    break;
                case 3:
                    findWorkoutById();
                    break;
                case 4:
                    updateWorkoutWeight();
                    break;
                case 5:
                    deleteWorkout();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void addWorkout() {
        System.out.print("Enter User ID: ");
        int userId = Integer.parseInt(scanner.nextLine());

        System.out.print("Exercise Name: ");
        String exerciseName = scanner.nextLine();

        System.out.print("Sets: ");
        int sets = Integer.parseInt(scanner.nextLine());

        System.out.print("Reps: ");
        int reps = Integer.parseInt(scanner.nextLine());

        System.out.print("Weight: ");
        double weight = Double.parseDouble(scanner.nextLine());

        Workout workout = new Workout(userId, exerciseName, sets, reps, weight);
        int id = workoutDao.create(workout);

        System.out.println("Workout created with ID: " + id);
    }

    private static void viewAllWorkouts() {
        List<Workout> workouts = workoutDao.findAll();

        if (workouts.isEmpty()) {
            System.out.println("No workouts found.");
        } else {
            workouts.forEach(System.out::println);
        }
    }

    private static void findWorkoutById() {
        System.out.print("Enter Workout ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        Optional<Workout> workout = workoutDao.findById(id);

        if (workout.isPresent()) {
            System.out.println(workout.get());
        } else {
            System.out.println("Workout not found.");
        }
    }

    private static void updateWorkoutWeight() {
        System.out.print("Enter Workout ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter New Weight: ");
        double newWeight = Double.parseDouble(scanner.nextLine());

        boolean updated = workoutDao.updateWeight(id, newWeight);

        if (updated) {
            System.out.println("Workout updated successfully.");
        } else {
            System.out.println("Workout not found.");
        }
    }

    private static void deleteWorkout() {
        System.out.print("Enter Workout ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean deleted = workoutDao.deleteById(id);

        if (deleted) {
            System.out.println("Workout deleted successfully.");
        } else {
            System.out.println("Workout not found.");
        }
    }
}
