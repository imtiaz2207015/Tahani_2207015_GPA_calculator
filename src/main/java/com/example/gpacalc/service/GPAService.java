package com.example.gpacalc.service;

import com.example.gpacalc.model.Course;

import java.util.List;

public class GPAService {

    public static double gradePoint(String grade) {
        if (grade == null) return 0.0;
        switch (grade.trim()) {
            case "A+": return 4.0;
            case "A": return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B": return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C": return 2.0;
            case "D": return 1.0;
            case "F": return 0.0;
            default: return 0.0;
        }
    }

    public static double calculateGPA(List<Course> courses) {
        double totalPoints = 0.0;
        double totalCredits = 0.0;
        for (Course c : courses) {
            double gp = gradePoint(c.getGrade());
            totalPoints += gp * c.getCredit();
            totalCredits += c.getCredit();
        }
        if (totalCredits == 0) return 0.0;
        return totalPoints / totalCredits;
    }
}
