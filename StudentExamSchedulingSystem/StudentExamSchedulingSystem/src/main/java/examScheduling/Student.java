package examScheduling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String studentID;
    public String name;
    public String email;
    public String phone;
    public String department;
    public int year;
    public String username;
    protected ArrayList<Exam> registeredExams;
    HashMap<Exam, Double> results;

    public Student(String studentID, String name, String email, String phone, 
                  String department, int year, String username) {
        this.studentID = studentID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.year = year;
        this.username = username;
        this.registeredExams = new ArrayList<>();
        this.results = new HashMap<>();
    }
public Student(){}

    Student(String name, String studentId) {
    }
    public void registerForExam(Exam exam) {
        if (!registeredExams.contains(exam)) {
            registeredExams.add(exam);
            if (!exam.registeredStudents.contains(this)) {
                exam.addStudent(this);
            }
        }
    }

    public void viewResults() {
        if (results.isEmpty()) {
            System.out.println("No results available yet");
            return;
        }
        
        
   
        
        for (Exam exam : results.keySet()) {
            System.out.println(exam.examName + ": " + results.get(exam) + "%");
        }
    }

    public ArrayList<Exam> getRegisteredExams() {
        return registeredExams;
    }

    public void addResult(Exam exam, double score) {
        results.put(exam, score);
    }
   

    String getName() {
     return name;   }

    String getStudentId() {
       return this.studentID; 
    }
    
    public String InsertFormat() {
    return String.join(",",
        String.valueOf(studentID),
        name,
        email,
        phone,
        department,
        String.valueOf(year),
        username
    );
}
    
   public void addStudent() {
    String userData_path = "src/main/java/Source_file/students.txt";
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(userData_path, true))) {
        writer.write(InsertFormat());
        writer.newLine();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
    
    public String DisplayFormat() {
    return "Student ID: " + studentID +
           " | Name: " + name +
           " | Email: " + email +
           " | Phone: " + phone +
           " | Department: " + department +
           " | Year: " + year +
           " | Username: " + username;
}

    public static List<Student> loadAllStudents(String path) {
    List<Student> students = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
        String line = reader.readLine();
        while (line != null) {
            String[] info = line.split(",");

            String studentID = info[0];
            String name = info[1];
            String email = info[2];
            String phone = info[3];
            String department = info[4];
            int year = Integer.parseInt(info[5]);
            String username = info[6];

            Student student = new Student(studentID, name, email, phone, department, year, username);
            students.add(student);

            line = reader.readLine();
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return students;
}

    
}