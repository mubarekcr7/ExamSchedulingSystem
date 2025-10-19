package Admin_pkg;
import examScheduling.Exam;
import java.util.ArrayList;
public class ExamRoomAssigner {
    public void assignRoom(Exam exam, String roomNumber) {
        if (exam == null) {
            System.out.println("❌ Error: No exam provided");
            return;
        }
        
        exam.roomNumber = roomNumber;
        System.out.println("✅ Successfully assigned " + roomNumber + " to " + exam.examName);
        
      
        ExamScheduler scheduler = new ExamScheduler();
        scheduler.saveExamUpdates();
    }
    public void viewRoomAssignments(Exam exam) {
        if (exam == null) {
            System.out.println("❌ Error: No exam provided");
            return;
        }
        
        System.out.println(exam.examName + " is assigned to: " + 
                         (exam.roomNumber != null ? exam.roomNumber : "No room assigned"));
    }
      public void viewAllRoomAssignments(ArrayList<Exam> exams) {
        System.out.println("\n📋 ROOM ASSIGNMENTS");
        System.out.println("========================");
        for (Exam exam : exams) {
            viewRoomAssignments(exam);
        }
        System.out.println("========================");
    }
}
