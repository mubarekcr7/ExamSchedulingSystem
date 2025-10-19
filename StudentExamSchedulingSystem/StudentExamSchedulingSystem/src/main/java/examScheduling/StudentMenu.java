package examScheduling;
import Admin_pkg.AttendanceTracker;
import Admin_pkg.ExamRoomAssigner;
import Admin_pkg.ExamScheduler;
import Admin_pkg.ResultManager;
import Admin_pkg.TextScheduleExporter;
import Admin_pkg.TimetablePrinter;
import Student_pkg.NotificationManager;
import Student_pkg.ReschedulingRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class StudentMenu extends Menu {
     
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private Student currentStudent; 
    private ExamScheduler examScheduler;
    
    public StudentMenu() {
        this.examScheduler = new ExamScheduler();
        // Load or create sample student
        this.currentStudent = examScheduler.findStudentById(532);
    }

    @Override
    public void DisplayMenu(Scanner input) {
        System.out.println("\n*****✋ WELCOME TO STUDENT MENU ✋*******");
        System.out.println("1. Display available exam schedules");
        System.out.println("2. Register for exams");
        System.out.println("3. View registered exam details");
        System.out.println("4. View exam room assignments");
        System.out.println("5. Request exam rescheduling");
        System.out.println("6. View exam schedules in text format");
        System.out.println("7. Print exam timetables");
        System.out.println("8. View exam results and performance summary");
        System.out.println("9. Provide feedback on exams");
        System.out.println("10. Receive notifications");
        System.out.println("11. Track attendance for past exams");
        System.out.println("12. Exit");
        System.out.println("*******************************************");
        handleInput(input);
    }

    @Override
    public void choiceOptionProcessing(Scanner input, int choice) {
        
            switch(choice) {
            case 1:
                examScheduler.displayExamSchedules();
                 DisplayMenu(input);
                break;
            case 2:
                registerNewStudentForExam(input);
                 DisplayMenu(input);
                break;
            case 3:
                viewallRegisteredExams();
                 DisplayMenu(input);
                break;
            case 4:
                viewRoomAssignments();
                 DisplayMenu(input);
                break;
            case 5:
                submitRequest(input);
                DisplayMenu(input);
                break;
            case 6:
                new TextScheduleExporter(examScheduler.examList).displaySchedule();
                 DisplayMenu(input);
                break;
            case 7:
                  printTimetable(input);
                  DisplayMenu(input);
                break;
            case 8:
               ResultManager manager = new ResultManager();
               manager.viewStudentResults();
                DisplayMenu(input);
                break;
            case 9:
                fedback(input);
                 DisplayMenu(input);
                
                break;
                case 10:
               recivenotification(input);
                DisplayMenu(input);
               break;
             case 11:
            atedance(input);
             DisplayMenu(input);
            break;
            case 12:
                System.out.println("Logging out... Goodbye!");
                break;
            default:
               System.out.println("Invalid choice, Please enter 1 upto 12");
                    DisplayMenu(input);
        }
    }

    private void registerNewStudentForExam(Scanner input) {
        input.nextLine(); // Clear buffer
        System.out.println("\n--- Student Registration ---");
        System.out.print("Enter Student ID: ");
        String newId = input.next();
        input.nextLine();
        
        System.out.print("Enter Name: ");
        String newName = input.nextLine();

        // Email validation
        System.out.print("Enter Email: ");
        String newEmail = input.nextLine();
        while (!newEmail.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {
            System.out.print("❌ Invalid email. Must be Gmail: ");
            newEmail = input.nextLine();
        }

        // Phone validation
        System.out.print("Enter Phone: ");
        String newPhone = input.nextLine();
        while (!newPhone.matches("^09\\d{8}$")) {
            System.out.print("❌ Invalid phone. Must start with 09 and be 10 digits: ");
            newPhone = input.nextLine();
        }

        // Username validation
        System.out.print("Enter Username (8 characters): ");
        String newUsername = input.nextLine();
        while (!newUsername.matches("^[A-Za-z0-9]{1,10}$")) {
            System.out.print("❌ Invalid username. Try again: ");
            newUsername = input.nextLine();
        }

        // Year validation
        System.out.print("Enter Year (2012-2017): ");
        int newYear = input.nextInt();
        input.nextLine();
        while (newYear < 2012|| newYear > 2017) {
            System.out.print("❌ Invalid year. Try again: ");
            newYear = input.nextInt();
            input.nextLine();
        }

        System.out.print("Enter Department: ");
        String newDept = input.nextLine();

       
        Student newStudent = new Student(newId, newName, newEmail, newPhone, newDept, newYear, newUsername);
        examScheduler.studentList.add(newStudent);
        StudentDatabase.saveStudents(examScheduler.studentList);
        this.currentStudent = newStudent;

        // Exam Registration
        System.out.println("\nAvailable Exams:");
        for (int i = 0; i < examScheduler.examList.size(); i++) {
            System.out.println((i + 1) + ". " + examScheduler.examList.get(i));
        }

        System.out.print("Select exam number to register: ");
        int examChoice = input.nextInt();
        Exam selectedExam = examScheduler.examList.get(examChoice - 1);
        
        // Register student for exam
        examScheduler.registerStudentForExam(newStudent, selectedExam);
        StudentDatabase.saveStudents(examScheduler.studentList);
        
        System.out.println("✅ Student " + newStudent.name + " registered for: " + selectedExam.examName);
    }


    private void viewRoomAssignments() {
        System.out.println("\nExam Room Assignments:");
        for (Exam exam : examScheduler.examList) {
            new ExamRoomAssigner().viewRoomAssignments(exam);
        }
    }

   
       private void viewallRegisteredExams() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your ID to view registered exams: ");
        String studId = input.next();

        String mData_path = "src/main/java/Source_file/exams.txt";

        Exam examLoader = new Exam("dummy", "dummy", LocalDate.now(), LocalTime.now());
        List<Exam> exams = examLoader.loadAllexam(mData_path);

        boolean found = false;
        for (Exam exam : exams) {
            if (exam.getStudId().equals(studId)) {
                System.out.println(exam.DisplayFormat());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No exams found for student ID: " + studId);
        }
    }

    private void atedance(Scanner input) {
        
        System.out.print("Enter Student ID to check attendance: ");
        String studentId = input.next();
        AttendanceTracker tracker = new AttendanceTracker();
        tracker.trackAttendance(studentId);    }

private void fedback(Scanner input) {
    input.nextLine();
 System.out.print("Enter your student ID: ");
 String studentId = input.nextLine();
 System.out.print("Enter exam ID: ");
 String examId = input.next();
 System.out.print("Enter your feedback: ");
   input.nextLine();
  String feedback = input.nextLine();
FeedbackManager fedbackmanager = new FeedbackManager(studentId,examId,feedback);
fedbackmanager.Addfedback();
}

    private void recivenotification(Scanner input) {
     System.out.print("Enter Your Student ID: ");
            String studentId = input.next();
           
            NotificationManager notificationManager=new NotificationManager();
            notificationManager.viewNotifications(studentId);    }

    private void submitRequest(Scanner input) {
    System.out.println("=== Submit Rescheduling Request ===");
    System.out.print("Enter your name: ");
    String name = input.nextLine();
     input.next();
    System.out.print("Enter student ID: ");
    String studentId = input.nextLine();
    input.next();
    System.out.print("Enter exam name: ");
    String examName = input.next();

    System.out.print("Enter original exam date (yyyy-MM-dd): ");
    String originalDateStr = input.next();

    System.out.print("Enter requested date (yyyy-MM-dd): ");
    String requestedDateStr = input.next();

    ReschedulingRequest.submitRequest(name, studentId, examName, originalDateStr, requestedDateStr);
}

    private void printTimetable(Scanner input) {
 System.out.print("Enter your student ID: ");
    String studentId = input.next();

    Student student = findStudentById(studentId); // or from scheduler.studentList
    if (student != null) {
        TimetablePrinter printer = new TimetablePrinter();
        printer.printTimetable(student);
    } else {
        System.out.println("Student not found.");
    }
  }

    private Student findStudentById(String studentId) {
        for (Student s : StudentDatabase.loadStudents()) {
        if (s.studentID.equals(studentId)) {
            return s;
        }
    }
    return null;
    }


 
}