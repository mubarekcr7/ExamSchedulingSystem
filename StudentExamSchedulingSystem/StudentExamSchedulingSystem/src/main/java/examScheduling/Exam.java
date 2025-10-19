package examScheduling;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Exam implements Serializable {
    private static final long serialVersionUID = 1L;
    public int examId;
    String studId;
    public String examName;
    public LocalDate date;
    public LocalTime time;
    public String roomNumber;
    public byte maxCapacity;
    public ArrayList<Student> registeredStudents = new ArrayList<>();

    public Exam() {}

    public Exam(String examName, LocalDate date, LocalTime time) {
    this.examId = (int)(Math.random() * 1000); // or use a better unique ID system
    this.examName = examName;
    this.date = date;
    this.time = time;
    this.maxCapacity = 40; // default capacity
    this.roomNumber = "TBA"; // default room
}

    
    public Exam(String studId, String examName, LocalDate date, LocalTime time) {
        this.examId = (int)(Math.random() * 1000); // You could use a better ID system
        this.studId = studId;
        this.examName = examName;
        this.date = date;
        this.time = time;
    }

    public Exam(int examId, String studId, String examName, LocalDate date, LocalTime time) {
        this.examId = examId;
        this.studId = studId;
        this.examName = examName;
        this.date = date;
        this.time = time;
    }

  

    public String getStudId() {
        return studId;
    }

    public String DisplayFormat() {
        return "Student ID: " + studId + " | Exam: " + examName + " | Date: " + date + " | Time: " + time + " | Exam ID: " + examId;
    }

    public void addStudent(Student student) {
        if (registeredStudents.size() < maxCapacity && !registeredStudents.contains(student)) {
            registeredStudents.add(student);
        }
    }

    public boolean isConflict(Exam other) {
        return this.date.equals(other.date) && this.time.equals(other.time);
    }

    @Override
    public String toString() {
        return examName + " (ID: " + examId + ") - Date: " + date + ", Time: " + time + 
               ", Room: " + (roomNumber != null ? roomNumber : "Not assigned") + 
               ", Registered: " + registeredStudents.size() + "/" + maxCapacity;
    }

    // Save format includes examId
    public String InsertFormat() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        return String.join(",", 
            String.valueOf(examId), 
            studId, 
            examName, 
            date.format(dateFormatter), 
            time.format(timeFormatter)
        );
    }

    // Save the exam to file
    public void addexam() {
        String userData_path = "src/main/java/Source_file/exams.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(userData_path, true))) {
            writer.write(InsertFormat());
            writer.newLine();
        } catch (Exception e) {
            System.out.println("Error writing exam to file: " + e.getMessage());
        }
    }

    // Load all exams with examId included
    public List<Exam> loadAllexam(String path) {
        List<Exam> examsinfo = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] mInfo = line.split(",");
                if (mInfo.length < 5) continue;

                int examId = Integer.parseInt(mInfo[0]);
                String studId = mInfo[1];
                String examName = mInfo[2];
                LocalDate date = LocalDate.parse(mInfo[3], dateFormatter);
                LocalTime time = LocalTime.parse(mInfo[4], timeFormatter);

                Exam exam = new Exam(examId, studId, examName, date, time);
                examsinfo.add(exam);
            }
        } catch (Exception e) {
            System.out.println("Error reading exam file: " + e.getMessage());
        }

        return examsinfo;
    }
    
    
}