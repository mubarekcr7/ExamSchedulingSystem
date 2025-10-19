package Admin_pkg;

import examScheduling.Exam;
import java.util.List;

public class TextScheduleExporter {
    private final List<Exam> exams;

    public TextScheduleExporter(List<Exam> exams) {
        this.exams = exams;
    }

    public void displaySchedule() {
        System.out.println("\nExam Schedule (Text Format):");
        System.out.println("====================================");
        for (Exam exam : exams) {
            System.out.println(exam.examName + " | " + exam.date + " | " + 
                              exam.time + " | " + exam.roomNumber);
        }
        System.out.println("====================================");
    }
}