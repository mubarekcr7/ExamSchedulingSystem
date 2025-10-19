package Admin_pkg;

import examScheduling.Exam;
import java.time.LocalDate;

public class EmergencyHandler {
    public void cancelExam(Exam exam) {
        System.out.println("Exam cancelled: " + exam.examName);
        
    }
    public void rescheduleExam(Exam exam, LocalDate newDate) {
        System.out.println("Exam rescheduled from " + exam.date + " to " + newDate);
        exam.date = newDate;
       
    }
}