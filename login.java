import java.util.Scanner;
public class login{
 public static void main(String[]args){
}
   




private String username;
private String password;
private String cellNumber;
private String firstName;
private Scanner sc = new Scanner(System.in);

public boolean checkUsername(String username) {
 return username.contains("_") && username.length() <= 5;
}
public boolean checkCellPhoneNumber(String cellNumber) {
 return cellNumber.matches("^\\+27\\d{9}$");
}
public String registerUser(){
 System.out.print("Enter first name:");
 firstName = sc. nextLine();
 


while(!checkUsername(username)){
System.out.print("username is not correctly formatted.it must contain'_' and be <=5 chars.\nEnter username:");
username = sc.nextLine();
System.out.println("Username successfully captured.");

System.out.print("Enter password:");
password = sc.nextLine();

System.out.println("Username successfully captured.");

System.out.print("Enter cell number +27:");
cellNumber = sc.nextLine();
while(! checkCellPhoneNumber(cellNumber)){
System.out.print("Invild cell number.use formart +27xxxxxxxx./nEnter cell number:");
cellNumber =sc.nextLine();
}
System.out.println("cell phone number successfully captured.");
return "User registerd successfully.";
}
public boolean loginUser(String enteredUsername,String enterdPassword){
  return 
  enterdUsername.equals(username)&& enteredPaaword.equals(password);
}
 returnLoginStatus(boolean loginsuccess){
 if (loginsuccess){
 return "welcome" + firstName 
 + ", it is great to see you again.";
 } else{
  return "Username or password incorrect, please try again.";
 }
 }
}

  

