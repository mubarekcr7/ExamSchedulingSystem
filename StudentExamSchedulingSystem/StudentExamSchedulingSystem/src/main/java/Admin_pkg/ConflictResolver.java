package Admin_pkg;
import examScheduling.Exam;
import java.util.List;
public class ConflictResolver {
    public void detectConflicts(List<Exam> exams) {
        boolean foundConflict = false;
        
        for (int i = 0; i < exams.size(); i++) {
            for (int j = i + 1; j < exams.size(); j++) {
                Exam exam1 = exams.get(i);
                Exam exam2 = exams.get(j);
                
                if (exam1.isConflict(exam2)) {
                    System.out.println("Conflict detected between:");
                    System.out.println("1. " + exam1);
                    System.out.println("2. " + exam2);
                    System.out.println("------------------------------------");
                    foundConflict = true;
                }
            }
        }
        
        if (!foundConflict) {
            System.out.println("No scheduling conflicts found");
        }
    }
}