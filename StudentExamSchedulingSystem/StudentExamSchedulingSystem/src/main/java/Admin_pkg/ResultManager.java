 package Admin_pkg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ResultManager {

   private final String examFile = "src/main/java/Source_file/exams.txt";
   private final  String resultFile = "src/main/java/Source_file/results.txt";
   private final  String studentFile = "src/main/java/Source_file/students.txt";
  public void viewStudentResults() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String studentId = input.nextLine();


        String studentName = null;

        // 1. Get student name
        try (BufferedReader reader = new BufferedReader(new FileReader(studentFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(studentId)) {
                    studentName = parts[1];
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading student file.");
            return;
        }

        if (studentName == null) {
            System.out.println("Student ID not found.");
            return;
        }

        // 2. Load exam info into a map using examId as key
        Map<String, String> examMap = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(examFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String examId = parts[0];
                    String examName = parts[1];
                    String date = parts[2];
                    String time = parts[3];
                    examMap.put(examId, examName + " (" + date + " " + time + ")");
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading exam file.");
            return;
        }

        // 3. Read results and display
        List<Integer> scores = new ArrayList<>();
        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(resultFile))) {
            String line;
            System.out.println("\nResults for " + studentName + " (" + studentId + "):");

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equals(studentId)) {
                    String examId = parts[1];
                    int score = Integer.parseInt(parts[2]);
                    String grade = parts[3];

                    String examName = examMap.getOrDefault(examId, "Unknown Exam");

                    scores.add(score);
                    System.out.println("- " + examName + ": Score = " + score + ", Grade = " + grade);
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading results file.");
            return;
        }

        if (!found) {
            System.out.println("No results found for this student.");
            return;
        }

        // 4. Performance summary
        int total = scores.size();
        int sum = scores.stream().mapToInt(Integer::intValue).sum();
        int max = scores.stream().mapToInt(Integer::intValue).max().orElse(0);
        int min = scores.stream().mapToInt(Integer::intValue).min().orElse(0);
        double average = (double) sum / total;

        System.out.println("\n--- Performance Summary ---");
        System.out.println("Total Exams Taken: " + total);
        System.out.printf("Average Score: %.2f\n", average);
        System.out.println("Highest Score: " + max);
        System.out.println("Lowest Score: " + min);

        String summary = average >= 85 ? "Excellent"
                         : average >= 70 ? "Good"
                         : average >= 50 ? "not bad"
                         : "Needs Improvement";

        System.out.println("Overall Performance: " + summary);
    }
 public void publishResultsByExam() {
  

    // Load exam info: examId -> examName
    Map<String, String> examNames = new HashMap<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(examFile))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                String examId = parts[0];
                String examName = parts[2];
                examNames.put(examId, examName);
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading exam file.");
        return;
    }

    // Group results by examId
    Map<String, List<String>> examResults = new HashMap<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(resultFile))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 3) {
                String studentId = parts[0];
                String examId = parts[1];
                String score = parts[2];

                String entry = "- " + studentId + ": Score = " + score;
                examResults.computeIfAbsent(examId, k -> new ArrayList<>()).add(entry);
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading result file.");
        return;
    }

    // Display the results
    System.out.println("========== Exam Results by Exam ==========");
    for (String examId : examResults.keySet()) {
        String examName = examNames.getOrDefault(examId, "Unknown Exam");
        System.out.println("\nExam: " + examName + " (ID: " + examId + ")");
        for (String result : examResults.get(examId)) {
            System.out.println(result);
        }
    }
    System.out.println("\n========== End of Report ==========");
}


}


