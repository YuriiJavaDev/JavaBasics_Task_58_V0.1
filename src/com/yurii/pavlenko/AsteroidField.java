package com.yurii.pavlenko;

/**
 * AsteroidField: Visualizes a 5x7 grid of asteroids.
 * Uses nested for-loops to render a rectangular field of stars.
 */
public class AsteroidField {
    public static void main(String[] args) {
        // Outer loop handles the rows (5 rows)
        for (int i = 0; i < 5; i++) {
            // Inner loop handles the columns (7 columns)
            for (int j = 0; j < 7; j++) {
                // Print the star symbol with a space
                System.out.print("⭐ ");
            }
            // Move to a new line after completing a full row of stars
            System.out.println();
        }
    }
}