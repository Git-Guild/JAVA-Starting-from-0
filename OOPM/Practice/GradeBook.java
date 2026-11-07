//TODO: Write a minimal console application that lets a teacher track up to n student exam grades, display them, and perform basic calculations like finding the top mark and the class average.

import java.util.Scanner;

class GradeBook {
    private int count, n;
    private int scores[];

    GradeBook(int n) {
        this.n = n > 0 ? n : 1; // Prevent zero or negative array sizes
        count = 0;
        scores = new int[this.n];
    }

    boolean addScore(int s) {
        if (count < n) {
            scores[count] = s;
            count++;
            return true;
        }
        return false;
    }

    void display() {
        if (count == 0) {
            System.out.println("No scores recorded yet!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.print(scores[i] + " ");
        }
        System.out.println();
    }

    int maxScore() {
        if (count == 0) return 0; // Guard clause for empty gradebook
        int max = scores[0];
        for (int i = 1; i < count; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }

    int minScore() {
        if (count == 0) return 0; // Guard clause for empty gradebook
        int min = scores[0];
        for (int i = 1; i < count; i++) {
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        return min;
    }

    double avgScore() {
        if (count == 0) return 0.0; // Prevent division by zero (NaN)
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += scores[i];
        }
        return sum / count;
    }
}

void main() {
    // Create a Scanner object to read from standard input
    Scanner scanner = new Scanner(System.in); 
    
    System.out.print("Enter the number of scores you want to add: ");
    int num = scanner.nextInt(); // Replaced IO.readInt() with scanner.nextInt()
    
    if (num <= 0) {
        System.out.println("Invalid number of scores. Exiting.");
        return;
    }

    GradeBook gb = new GradeBook(num);
    int score;
    
    for (int i = 0; i < num; i++) {
        System.out.print("Enter score " + (i + 1) + ": ");
        score = scanner.nextInt(); // Replaced IO.readInt() with scanner.nextInt()
        if (gb.addScore(score)) {
            System.out.println("Score added!");
        } else {
            System.out.println("Gradebook is full! Score not added.");
        }
    }
    
    System.out.print("Recorded Scores: ");
    gb.display();
    System.out.println("Highest score: " + gb.maxScore());
    System.out.println("Lowest score: " + gb.minScore());
    System.out.println("Average score: " + gb.avgScore());
    
    scanner.close(); // Clean up the scanner resource
}