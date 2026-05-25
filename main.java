

import java.util.Scanner;

public class main{
 public static void main(String[]args){
   
 Scanner Sc = new 
 Scanner(System.in);
 login login = new login();
 login.registerUser();
 
 boolean loggedIn = false;
 while (!loggedIn){
  System.out.print("Enter username to login");
  String user = Sc.nextLine();
  System.out.print("Enter password to login:");
  String pass = Sc.nextLine();
  loggedIn =
 login.loginUser(user,pass);
 System.out.println(login.returnLoginStatus(loggedIn));
 
 System.out.println("welcome to QuickChat.");
 boolean quit = false;
 while (! quit){
  
  System.out.println("\nChoose an option:");
  System.out.println("1) send messages");
  System.out.println("2) show recently sent messages");
  System.out.println("3) Quit");
  String choice = Sc.nextLine();
  
  switch (choice){
      case "1":
      System.out.print("how many messages do you want to send ?");
      int numMessages = Integer.parseInt(Sc.nextLine());
      
for(int i = 0;i< numMessages; i++)
 System.out.print("Enter recipient cell number with +27:");
 String recipient =
   Sc.nextLine();
 System.out.print("Enter message(max 250 chars):");
 String msg =
    Sc.nextLine();
 if (!Message.checkMessageLength(msg)){
     int over = msg.length()-250;
     System.out.println("message exceeds 250 characters by "+ over +". try again.");
     i--;
     continue;
 }
Message messageObj = Message(i,recipient,msg);
 System.out.println(messageObj.checkRecipient());
 
 if (! messageObj.checkRecipentCell(). equals("cell phone number successfully captured."))
    i--;
 continue;
      }
System.out.println("Message ID generated:" + message.getMessageID());
System.out.println("Message hash:" + messageObj.getMessagehash());
System.out.println("Choose:\n1 send Message\n2) Diaregard Message\n3 store message)");
int sendChoice =
    Integer.parseInt(Sc.nextLine());
String result =
 messageObj.sentMessage(sendChoice);
System.out.println(result);
  }
  System.out.println("Total messages sent:" + message.returnTotalMessages());
  break;
  case "1":{
  System.Out.println("comming soon");
  break;
  case"3":{
  quit = true;
  
  System.Out.println("Total messages sent: + Message.returnTotalMessagess()");
  break;
  default:
  System.Out.println("Invalid option.");
 }
 }
 Sc.close();
 }
}
 
      
  
 
 
  
         

