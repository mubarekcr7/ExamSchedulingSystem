package examScheduling;

import java.io.*;
public class FeedbackManager {
 private final String FEEDBACK_FILE = "src/main/java/Source_file/feedback.txt";
 String studId;
 String examId;
 String feddback;
    public FeedbackManager(String studid,String examid,String feddback) {
       this.studId=studid;
       this.examId=examid;
       this.feddback=feddback;
    }

   public FeedbackManager() {}

   



    public void viewFeedback(String examId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(FEEDBACK_FILE))) {
            String line;
            boolean found = false;
            System.out.println("\nFeedback for Exam ID: " + examId);
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 3);
                if (parts.length == 3 && parts[1].trim().equals(examId)) {
                    found = true;
                    System.out.println("Student ID: " + parts[0].trim() + " - Feedback: " + parts[2].trim());
                }
            }
            if (!found) {
                System.out.println("No feedback found for this exam.");
            }
        } catch (IOException e) {
            System.err.println("Error reading feedback: " + e.getMessage());
        }
    }

  public String fedbackInsertFormat(){
 return String.join(",",studId,examId,feddback);
} 
      void Addfedback() {
     try(BufferedWriter writer = new BufferedWriter(new FileWriter(FEEDBACK_FILE,true))){
         writer.write(fedbackInsertFormat());
         writer.newLine();
         System.out.println("feedback sent sucessfuly");
     }
     catch(Exception e){}
  }
}

