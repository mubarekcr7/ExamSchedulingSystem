package Admin_pkg;
import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
public class AttendanceTracker {
    private final String examFilePath = "src/main/java/Source_file/exams.txt";
    private final String attendanceFilePath = "src/main/java/Source_file/attendance.txt";
    public void trackAttendance(String studentId) {
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    List<String> attendedExams = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(examFilePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 5 && parts[1].equals(studentId)) {
                String examId = parts[0];    // examId
                String examName = parts[2];
                String date = parts[3];
                String time = parts[4];

                String attendanceLine = studentId + "," + examId + "," + examName + "," + date + "," + time;
                attendedExams.add(attendanceLine);
            }
        }

        if (!attendedExams.isEmpty()) {
            saveAttendance(attendedExams);
            System.out.println("\n--- Attendance Record ---");
            for (String record : attendedExams) {
                String[] parts = record.split(",");
                System.out.println("You attended \"" + parts[2] + "\" on " + parts[3] + " at " + parts[4]);
            }
        } else {
            System.out.println("No attended exams found for student: " + studentId);
        }

    } catch (IOException e) {
        System.out.println("Error reading exam file: " + e.getMessage());
    }
}
private void saveAttendance(List<String> attendedExams) {
    String path = "src/main/java/Source_file/attendance.txt";

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, true))) {
        for (String record : attendedExams) {
            writer.write(record);
            writer.newLine();
        }
        
    } catch (IOException e) {
        System.out.println("Error saving attendance: " + e.getMessage());
    }
}


}
