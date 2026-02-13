package com.example.dao;

import com.example.db.Db;
import com.example.model.Workout;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WorkoutDao {

    public int create(Workout workout) {
        String sql = """
                INSERT INTO workouts 
                (user_id, exercise_name, sets, reps, weight, workout_date) 
                VALUES (?, ?, ?, ?, ?, ?) 
                RETURNING id
                """;

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, workout.getUserId());
            ps.setString(2, workout.getExerciseName());
            ps.setInt(3, workout.getSets());
            ps.setInt(4, workout.getReps());
            ps.setDouble(5, workout.getWeight());
            ps.setDate(6, Date.valueOf(workout.getWorkoutDate()));

            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                int id = rs.getInt("id");
                workout.setId(id);
                return id;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error creating workout", e);
        }
    }


    public List<Workout> findAll() {
        String sql = """
                SELECT id, user_id, exercise_name, sets, reps, weight, workout_date 
                FROM workouts 
                ORDER BY id
                """;

        List<Workout> results = new ArrayList<>();

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                results.add(mapRow(rs));
            }
            return results;

        } catch (SQLException e) {
            throw new RuntimeException("Error reading workouts", e);
        }
    }

    public Optional<Workout> findById(int id) {
        String sql = """
                SELECT id, user_id, exercise_name, sets, reps, weight, workout_date 
                FROM workouts 
                WHERE id = ?
                """;

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error finding workout by id", e);
        }
    }

    public boolean updateWeight(int id, double newWeight) {
        String sql = "UPDATE workouts SET weight = ? WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newWeight);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            return rows == 1;

        } catch (SQLException e) {
            throw new RuntimeException("Error updating workout", e);
        }
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM workouts WHERE id = ?";

        try (Connection conn = Db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            return rows == 1;

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting workout", e);
        }
    }

    private Workout mapRow(ResultSet rs) throws SQLException {
        return new Workout(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getString("exercise_name"),
                rs.getInt("sets"),
                rs.getInt("reps"),
                rs.getDouble("weight"),
                rs.getDate("workout_date").toLocalDate()
        );
    }
}
