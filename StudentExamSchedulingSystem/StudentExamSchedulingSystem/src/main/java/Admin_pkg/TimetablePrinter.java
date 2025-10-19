package Admin_pkg;

import examScheduling.Exam;
import examScheduling.Student;

public class TimetablePrinter {
    public void printTimetable(Student student) {
        if (student == null) {
            System.out.println("❌ Error: No student data provided");
            return;
        }

        if (student.getRegisteredExams().isEmpty()) {
            System.out.println("ℹ️ No exams registered for " + student.name);
            return;
        }

        printHeader(student);
        printExamSchedule(student);
        printFooter();
    }

    private void printHeader(Student student) {
        System.out.println("\n📅 EXAM TIMETABLE FOR " + student.name.toUpperCase());
        System.out.println("==================================================");
        System.out.printf("%-20s %-12s %-10s %-10s%n", 
                        "Student ID", "Department", "Year", "Username");
        System.out.printf("%-20s %-12s %-10s %-10s%n",
                        student.studentID,
                        student.department,
                        student.year,
                        student.username);
        System.out.println("==================================================");
        System.out.printf("%-15s %-12s %-10s %-10s%n", 
                        "Exam", "Date", "Time", "Room");
        System.out.println("--------------------------------------------------");
    }

    private void printExamSchedule(Student student) {
        for (Exam exam : student.getRegisteredExams()) {
            System.out.printf("%-15s %-12s %-10s %-10s%n",
                exam.examName,
                exam.date,
                exam.time,
                exam.roomNumber != null ? exam.roomNumber : "TBA");
        }
    }

    private void printFooter() {
        System.out.println("==================================================");
        System.out.println("Legend: TBA = To Be Announced");
        System.out.println("==================================================");
    }
}

