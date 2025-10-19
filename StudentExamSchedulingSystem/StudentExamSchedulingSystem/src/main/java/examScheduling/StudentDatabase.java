package examScheduling;

import java.io.*;
import java.util.ArrayList;

public class StudentDatabase {
    public static final String STUDENT_FILE = "students.dat";
    public static final String EXAM_FILE = "exams.dat";

    public static void saveStudents(ArrayList<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STUDENT_FILE))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Student> loadStudents() {
        File file = new File(STUDENT_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STUDENT_FILE))) {
            return (ArrayList<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void saveExams(ArrayList<Exam> exams) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(EXAM_FILE))) {
            oos.writeObject(exams);
        } catch (IOException e) {
            System.out.println("Error saving exams: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Exam> loadExams() {
        File file = new File(EXAM_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(EXAM_FILE))) {
            return (ArrayList<Exam>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading exams: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void updateStudent(Student student) {
        ArrayList<Student> students = loadStudents();
        boolean found = false;
        
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).studentID == student.studentID) {
                students.set(i, student);
                found = true;
                break;
            }
        }
        
        if (!found) {
            students.add(student);
        }
        
        saveStudents(students);
    }
} 