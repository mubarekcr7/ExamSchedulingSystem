package Admin_pkg;

import examScheduling.Exam;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportGenerator {
    public void generateRegistrationReport(ArrayList<Exam> exams) {
        System.out.println("\nRegistration Report:");
        System.out.println("====================================");
        for (Exam exam : exams) {
            System.out.printf("%-15s: %d/%d students registered\n", 
                exam.examName, exam.registeredStudents.size(), exam.maxCapacity);
        }
        System.out.println("====================================");
    }

    public void generateAttendanceReport(ArrayList<Exam> exams) {
        System.out.println("\nAttendance Report:");
        System.out.println("====================================");
        for (Exam exam : exams) {
            System.out.printf("%-15s: %d students attended\n", 
                exam.examName, exam.registeredStudents.size());
        }
        System.out.println("====================================");
    }

     public void generateExamResultsReport() {
    String studentFile = "src/main/java/Source_file/students.txt";
    String examFile = "src/main/java/Source_file/exams.txt";
    String resultFile = "src/main/java/Source_file/results.txt";

    Map<String, String> studentMap = new HashMap<>();
    Map<String, String[]> examMap = new HashMap<>();
    Map<String, List<String[]>> examResultsMap = new HashMap<>();

    // Load students
    try (BufferedReader reader = new BufferedReader(new FileReader(studentFile))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 2) {
                studentMap.put(parts[0], parts[1]); // studentId -> name
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading student file.");
        return;
    }

    // Load exams
    try (BufferedReader reader = new BufferedReader(new FileReader(examFile))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 5) {
                String examId = parts[0];
                String examName = parts[2];
                String date = parts[3];
                String time = parts[4];
                examMap.put(examId, new String[]{examName, date, time});
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading exam file.");
        return;
    }

    // Load results
    try (BufferedReader reader = new BufferedReader(new FileReader(resultFile))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 4) {
                String studentId = parts[0];
                String examId = parts[1];
                String score = parts[2];
                String grade = parts[3];
                examResultsMap
                    .computeIfAbsent(examId, k -> new ArrayList<>())
                    .add(new String[]{studentId, score, grade});
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading result file.");
        return;
    }

    // Print the report
    System.out.println("========== Exam Results Report ==========\n");

    for (String examId : examResultsMap.keySet()) {
        String[] examInfo = examMap.getOrDefault(examId, new String[]{"Unknown Exam", "N/A", "N/A"});
        String examName = examInfo[0];
        String date = examInfo[1];
        String time = examInfo[2];

        System.out.println("Exam: " + examName + " (" + date + " " + time + ") (ID: " + examId + ")");

        List<String[]> results = examResultsMap.get(examId);
        List<Integer> scores = new ArrayList<>();

        for (String[] result : results) {
            String studentId = result[0];
            int score = Integer.parseInt(result[1]);
            String grade = result[2];
            scores.add(score);

            String studentName = studentMap.getOrDefault(studentId, "Unknown Student");
            System.out.println("- " + studentName + " (" + studentId + "): Score = " + score + ", Grade = " + grade);
        }

        double avg = scores.stream().mapToInt(Integer::intValue).average().orElse(0);
        int max = scores.stream().mapToInt(Integer::intValue).max().orElse(0);
        int min = scores.stream().mapToInt(Integer::intValue).min().orElse(0);
        int total = scores.size();

        System.out.println("Summary:");
        System.out.printf(" - Average Score: %.2f\n", avg);
        System.out.println(" - Highest Score: " + max);
        System.out.println(" - Lowest Score: " + min);
        System.out.println(" - Total Students: " + total);
        System.out.println();
    }

    System.out.println("========== End of Report ==========");
}
}    