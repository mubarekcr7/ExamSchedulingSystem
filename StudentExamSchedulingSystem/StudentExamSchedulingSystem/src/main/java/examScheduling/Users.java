
package examScheduling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class Users {
String username;
String studentID;
String name; String email;
String department;
String password;
public Users(){}
public Users( String name, String email, String username,String password, String studentID, String department){
        this.studentID = studentID;
        this.name = name;
        this.email = email;
        this.department = department;
        this.password=password;
        this.username = username;
        
}
public String UserInsertFormat(){
 return String.join(",",name,email,username,password,studentID,department,"student");
} 
public String UserDisplayFormat(){
   return "name:   "+name+"    email: "+email +"    username: "+username 
           +"password:"+password +" studentID: "+studentID +"    department: "+department+ " UserType: student";
}
public List<Users> loadAllUsers(String path){
    List<Users> usersinfo = new ArrayList<>();  
     try{
         BufferedReader reader = new BufferedReader(new FileReader(path));
         String line = reader.readLine();
                  
          while (line!=null) {
             String userInfo[] =line.split(",");
             Users user = new Users(userInfo[0],userInfo[1],userInfo[2],userInfo[3],userInfo[4],userInfo[5]);
             line = reader.readLine();
             usersinfo.add(user);
         }
        }
     catch(Exception e){}

return usersinfo;
}
  void AddUser() {
        String userData_path = "src/main/java/Source_file/users.txt";
     try(BufferedWriter writer = new BufferedWriter(new FileWriter(userData_path,true))){
         writer.write(UserInsertFormat());
         writer.newLine();
     }
     catch(Exception e){}
  }
}
