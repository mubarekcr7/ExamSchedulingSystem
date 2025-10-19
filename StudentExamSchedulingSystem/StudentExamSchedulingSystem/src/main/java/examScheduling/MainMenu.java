
package examScheduling;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;
public class MainMenu extends Menu{
       
 public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int choice =0;
         while(true){
           new MainMenu().DisplayMenu(input); 
         }    
    }
 @Override
 public void DisplayMenu(Scanner input){
   
         System.out.println("================================================");
         System.out.println(" ⌚ WELL COME TO STUDENT EXAM SCHEDULING SYSTEM ⌚");
         System.out.println("================================================");
         System.out.println("1,login");
         System.out.println("2,signup");
         System.out.println("3,exit");
         handleInput(input);
 }
 @Override
 public void choiceOptionProcessing(Scanner input, int choice) {
    switch(choice){
        case 1: LoginScreen(input);
            break;
        case 2:
            signup(input);
            break;
        case 3: System.out.println("Exiting...... Godbaye!");
                System.exit(0);
                break;
        default:System.out.println("Invalid choice, Please enter 1 or 2");
    }
}
 private static void LoginScreen(Scanner input) {
        System.out.print("**************************************************");
        System.out.println("\n---====<| Welcome to LoginScreen |>====---");
        System.out.println("***************************************************");
        System.out.print("Enter Username: ");
        String username = input.next();
        System.out.print("Enter Password: ");
        String password = input.next();  
        String utype = checkUser(input,username,password);
        
        if (utype.equalsIgnoreCase("admin")) {            
            AdminMenu aMenu = new AdminMenu();
            aMenu.DisplayMenu(input);
         }
        else if (utype.equalsIgnoreCase("student")) {
            StudentMenu sMenu = new StudentMenu();
            sMenu.DisplayMenu(input);
        }
        else{
            System.out.println("Invalid Useraname or password, Please Try again!");
            LoginScreen(input);
        }   
 }

 private static String checkUser(Scanner input, String username, String password) {
     String userData_path = "src/main/java/Source_file/users.txt";
     String usertype = "";
     try{
         BufferedReader reader = new BufferedReader(new FileReader(userData_path));
         String line = reader.readLine();
          while (line!=null) {
             String userInfo[] =line.split(",");
               if(userInfo[2].equalsIgnoreCase(username)&& userInfo[3].equalsIgnoreCase(password)){
                   if(userInfo[6].equalsIgnoreCase("admin")){
                       usertype ="admin";
                   }
                   else{
                       usertype= "student";
                   }
               }         
              line = reader.readLine();
         }
        }
     catch(Exception e){}
     return usertype;
 }

    private void signup(Scanner input) {
    String username;
    String studentID;
    String password;
    String name;
    String email;
    String department;
         System.out.print("enter fullname:");
         name= input.next();
         input.nextLine();
         System.out.print("enter email:");
         email = input.next();
         while (!email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {
            System.out.print("❌ Invalid email. Must be Gmail: ");
            email = input.next();
            input.nextLine();
        }
        
         System.out.print("enter username:");
         username=input.next();
         input.nextLine();
         System.out.print("input password:");
         password=input.next();
         System.out.print("enter student id:"); 
         studentID=input.next();
         System.out.print("enter departement:");
         department=input.next();
         Users user=new Users(name,email,username,password,studentID,department);
         user.AddUser();
    }
}

    

