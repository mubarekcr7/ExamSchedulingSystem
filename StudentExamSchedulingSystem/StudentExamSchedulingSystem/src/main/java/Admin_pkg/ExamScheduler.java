package Admin_pkg;
import examScheduling.Exam;
import examScheduling.Student;
import examScheduling.StudentDatabase;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public final class ExamScheduler {
    public ArrayList<Exam> examList;
    public ArrayList<Student> studentList;

    public ExamScheduler() {
        this.examList = StudentDatabase.loadExams();
        this.studentList = StudentDatabase.loadStudents();
        
        if (examList.isEmpty()) {
            initializeDefaultExams();
        }
    }

    public void initializeDefaultExams() {
        Exam exam1 = new Exam("Economics", LocalDate.of(2025, 5, 10), LocalTime.of(8, 0));
        exam1.maxCapacity = 40;
        
        Exam exam2 = new Exam("Physics", LocalDate.of(2025, 5, 11), LocalTime.of(8, 0));
        exam2.maxCapacity = 40;
        
        Exam exam3 = new Exam("Maths", LocalDate.of(2025, 5, 12), LocalTime.of(8, 0));
        exam3.maxCapacity = 40;
        
        Exam exam4 = new Exam("English", LocalDate.of(2025, 5, 13), LocalTime.of(8, 0));
        exam4.maxCapacity = 40;
        
        examList.add(exam1);
        examList.add(exam2);
        examList.add(exam3);
        examList.add(exam4);
        
        StudentDatabase.saveExams(examList);
    }

    public void addExam(Exam exam) {
        examList.add(exam);
        StudentDatabase.saveExams(examList);
    }

    public void registerStudentForExam(Student student, Exam exam) {
        if (!exam.registeredStudents.contains(student)) {
            if (exam.registeredStudents.size() < exam.maxCapacity) {
                exam.addStudent(student);
                student.registerForExam(exam);
                
                if (!studentList.contains(student)) {
                    studentList.add(student);
                }
                
                StudentDatabase.saveStudents(studentList);
                StudentDatabase.saveExams(examList);
            } else {
                System.out.println("Exam is at full capacity");
            }
        } else {
            System.out.println("Student already registered for this exam");
        }
    }

 public void displayExamSchedules() {
    if (examList.isEmpty()) {
        System.out.println("No exams scheduled yet");
        return;
    }
    
    System.out.println("\n📅 CURRENT EXAM SCHEDULE");
    System.out.println("==================================================");
    System.out.printf("%-4s %-15s %-12s %-8s %-10s %-10s%n", 
                    "No.", "Exam", "Date", "Time", "Room", "Capacity");
    System.out.println("--------------------------------------------------");
    
    for (int i = 0; i < examList.size(); i++) {
        Exam exam = examList.get(i);
        System.out.printf("%-4d %-15s %-12s %-8s %-10s %d/%d%n",
                        i+1,
                        exam.examName,
                        exam.date,
                        exam.time,
                        exam.roomNumber != null ? exam.roomNumber : "TBA",
                        exam.registeredStudents.size(),
                        exam.maxCapacity);
    }
    System.out.println("==================================================");
}
    public Student findStudentById(int i) {
        return null;
    }
    public void saveExamUpdates() {
    StudentDatabase.saveExams(this.examList);
}
}