package Student_pkg;

import java.io.*;

public class NotificationManager {
    String studId;
    String message;
    public NotificationManager(){}
 public NotificationManager(String studid,String notification) {
  this.studId=studid;
  this.message=notification;
  
  } 
    
    private final String notificationFilePath = "src/main/java/Source_file/notifications.txt";

    public void viewNotifications(String studentId) {
        boolean found = false;
        System.out.println("\n--- Notifications for Student ID: " + studentId + " ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(notificationFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2 && parts[0].trim().equals(studentId.trim())) {
                    System.out.println("- " + parts[1]);
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading notifications: " + e.getMessage());
        }

        if (!found) {
            System.out.println("No notifications found for this student.");
        }
    }
    
    
     public   void Addnotification() {
        String userData_path = notificationFilePath;
     try(BufferedWriter writer = new BufferedWriter(new FileWriter(userData_path,true))){
         writer.write(notificationInsertFormat());
         writer.newLine();
           System.out.println("notification sent sucessfuly");
     }
     catch(Exception e){}
  }
  public String notificationInsertFormat(){
 return String.join(",",studId,message);
} 
}
    
    

