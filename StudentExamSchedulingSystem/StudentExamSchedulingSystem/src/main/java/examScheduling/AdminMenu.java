package examScheduling;
import Admin_pkg.ConflictResolver;
import Admin_pkg.EmergencyHandler;
import Admin_pkg.ExamRoomAssigner;
import Admin_pkg.ExamScheduler;
import Admin_pkg.ReportGenerator;
import Admin_pkg.ResultManager;
import Student_pkg.NotificationManager;
import Student_pkg.ReschedulingRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
 
public class AdminMenu extends Menu {
    private ExamScheduler examScheduler;
    private ExamRoomAssigner roomAssigner;
    private ReportGenerator reportGenerator;
    private ConflictResolver conflictResolver;
    private ResultManager resultManager;

    private ReschedulingRequest reschedulingRequest;
    private EmergencyHandler emergencyHandler;

    public AdminMenu() {
        this.examScheduler = new ExamScheduler();
        this.roomAssigner = new ExamRoomAssigner();
        this.reportGenerator = new ReportGenerator();
        this.conflictResolver = new ConflictResolver();
        this.resultManager = new ResultManager();
       

        this.emergencyHandler = new EmergencyHandler();
    }

    @Override
    public void DisplayMenu(Scanner input) {
        System.out.println("\n*****✋ WELCOME TO ADMIN MENU ✋*******");
        System.out.println("1. Create and manage exam schedules");
        System.out.println("2. Track attendance during exams");
        System.out.println("3. Resolve exam conflicts");
        System.out.println("4. Approve/reject exam rescheduling requests");
        System.out.println("5. Publish exam results");
        System.out.println("6. Notify students");
        System.out.println("7. View aggregated feedback");
        System.out.println("8. Generate reports");
        System.out.println("9. Manage exam room assignments");
        System.out.println("10. Handle emergency cancellations");
        System.out.println("11. Exit");
        System.out.println("*******************************************");
        handleInput(input);
    }

    @Override
    public void choiceOptionProcessing(Scanner input, int choice) {
        switch(choice) {
            case 1:
               manageExamSchedules(input);
               DisplayMenu(input);
                 break;
            case 2:
                trackAttendance(input);
                DisplayMenu(input);
                   break;
            case 3:
               resolveConflicts();
               DisplayMenu(input);
                  break;
            case 4:
           reschedulingRequest.processRequests(input);
               DisplayMenu(input);
                 break;
            case 5:
               resultManager.publishResultsByExam();
               DisplayMenu(input);
                break;
            case 6:
                notifyStudents(input);
                DisplayMenu(input);
                break;
            case 7:
                viewfedback(input);
                 DisplayMenu(input);
                 break;
            case 8:
               generateReports(input);
               DisplayMenu(input);
                 break;
            case 9:
               manageroomassigment(input); 
               DisplayMenu(input);
                  break;
            case 10:
                 handleEmergencies(input);
                 DisplayMenu(input);
                   break;
            case 11:
                System.out.println("Logging out... Goodbye!");
                break;
            default:
               System.out.println("Invalid choice, Please enter 1 upto 11");
                    DisplayMenu(input);
                    
        }
    }

    private void manageExamSchedules(Scanner input) {
        System.out.println("\n1. Add new exam");
        System.out.println("2. View all exams");
        System.out.println("3. Remove exam");
        System.out.println("4. logout");
        System.out.print("Enter choice: ");
        int subChoice = input.nextInt();
        input.nextLine();

        switch(subChoice) {
            case 1:
                addNewExam(input);
                DisplayMenu(input);
                   break;
            case 2:
                examScheduler.displayExamSchedules();
                DisplayMenu(input);
                   break;
            case 3:
                removeExam(input);
                DisplayMenu(input);
                  break;
            case 4:
                System.out.println("Logout ...thanks!");          
                  break;
            default:
                System.out.println("Invalid choice");
                DisplayMenu(input);
        }
    }

    private void addNewExam(Scanner input) {
        System.out.print("Enter exam name: ");
        String name = input.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(input.nextLine());
        System.out.print("Enter time (HH:MM): ");
        LocalTime time = LocalTime.parse(input.nextLine());
        System.out.print("Enter max capacity: ");
        int capacity = input.nextInt();

        Exam newExam = new Exam(name, date, time);
        newExam.maxCapacity = (byte) capacity;
        examScheduler.addExam(newExam);
        StudentDatabase.saveExams(examScheduler.examList);
        System.out.println("Exam added successfully");
    }

    private void removeExam(Scanner input) {
        examScheduler.displayExamSchedules();
        System.out.print("Enter exam number to remove: ");
        int examNum = input.nextInt();
        if (examNum < 1 || examNum > examScheduler.examList.size()) {
            System.out.println("Invalid exam number");
            return;
        }
        
        Exam removedExam = examScheduler.examList.remove(examNum - 1);
        StudentDatabase.saveExams(examScheduler.examList);
        System.out.println("Removed exam: " + removedExam.examName);
    }

    private void trackAttendance(Scanner input) {
        examScheduler.displayExamSchedules();
        System.out.print("Enter exam number to track attendance: ");
        int examNum = input.nextInt();
        if (examNum < 1 || examNum > examScheduler.examList.size()) {
            System.out.println("Invalid exam number");
            return;
        }

        Exam exam = examScheduler.examList.get(examNum - 1);
        System.out.println("Attendance for " + exam.examName + ":");
        for (Student student : exam.registeredStudents) {
            System.out.println(student.name + " - Present");
        }
    }

    private void resolveConflicts() {
        System.out.println("\nChecking for scheduling conflicts...");
        conflictResolver.detectConflicts(examScheduler.examList);
    }

    private void notifyStudents(Scanner input) {
           input.nextLine();
           System.out.print("Enter Student ID: ");
           String studentId = input.next(); // ensure this returns a valid ID
            System.out.print("Enter Notification Message: ");
            input.nextLine();
           String message = input.nextLine();
          
           NotificationManager notificationmanager=new NotificationManager(studentId,message);
           notificationmanager.Addnotification();
    }


    private void generateReports(Scanner input) {
        
        System.out.println("\nGenerating Reports...");
        System.out.println("1,generate registration report");
         System.out.println("2,generate attendance  report");
            System.out.println("3,generate exam result  report");
            int choice;
            choice=input.nextInt();
            switch(choice){
                case 1:
        reportGenerator.generateRegistrationReport(examScheduler.examList);
        System.out.println("Reports generated successfully");
        DisplayMenu(input);
        break;
                case 2:
         reportGenerator.generateAttendanceReport(examScheduler.examList);
         System.out.println("Reports generated successfully");
          DisplayMenu(input);
            break;
                case 3:
                    
        reportGenerator.generateExamResultsReport();

        System.out.println("Reports generated successfully");
         DisplayMenu(input);
        break;
     
                default:
                System.out.println("Invalid choice, Please enter 1 upto 11");
                 DisplayMenu(input);
            }
    }
    private void manageRoomAssignments(Scanner input) {
        examScheduler.displayExamSchedules();
        System.out.print("Enter exam number to assign room: ");
        int examNum = input.nextInt();
        if (examNum < 1 || examNum > examScheduler.examList.size()) {
            System.out.println("Invalid exam number");
            return;
        }

        Exam exam = examScheduler.examList.get(examNum - 1);
        System.out.print("Enter room number: ");
        String room = input.next();
        
        roomAssigner.assignRoom(exam, room);
        System.out.println("Room assigned successfully");
    }

    private void handleEmergencies(Scanner input) {
        examScheduler.displayExamSchedules();
        System.out.println("1. Cancel exam");
        System.out.println("2. Reschedule exam");
        System.out.print("Enter choice: ");
        int action = input.nextInt();
        
        System.out.print("Enter exam number: ");
        int examNum = input.nextInt();
        if (examNum < 1 || examNum > examScheduler.examList.size()) {
            System.out.println("Invalid exam number");
            return;
        }

        Exam exam = examScheduler.examList.get(examNum - 1);
        
        if (action == 1) {
            emergencyHandler.cancelExam(exam);
            System.out.println("Exam cancelled successfully");
        } else {
            System.out.print("Enter new date (YYYY-MM-DD): ");
            LocalDate newDate = LocalDate.parse(input.next());
            emergencyHandler.rescheduleExam(exam, newDate);
            System.out.println("Exam rescheduled successfully");
        }
    }

    private void viewfedback(Scanner input) {
                    System.out.print("Enter exam ID to view feedback: ");
                    String examIdForViewingFeedback = input.next();
                    FeedbackManager feedbackManager = new FeedbackManager(); 
                    feedbackManager.viewFeedback(examIdForViewingFeedback);
    }

    private void manageroomassigment(Scanner input) {
 
        examScheduler.displayExamSchedules();
    System.out.print("Enter exam number to assign room: ");
    int examNum = input.nextInt();
    input.nextLine(); // consume newline
    
    if (examNum >= 1 && examNum <= examScheduler.examList.size()) {
        Exam exam = examScheduler.examList.get(examNum - 1);
        System.out.print("Enter room number: ");
        String room = input.nextLine();
        
        // Assign and immediately refresh
        exam.roomNumber = room;
        StudentDatabase.saveExams(examScheduler.examList);
        System.out.println("✅ Room assigned successfully!");
        
        // Show updated schedule
        examScheduler.displayExamSchedules();
    } else {
        System.out.println("❌ Invalid exam number");
    }    }
    
}