

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.json.simple.JSONArray;
import org.json.simple.JSONbject;

public class Message{
 private long messageID;
 private int numMessagesSent;
 private String recipent;
 private String message;
 private String messageHash;
 private Static ArrayList<Message>
  sentMessages = new ArrayList<>();
  
  public Message (int numMessagesSent, String recipent, String message){
  this.messageID =
  generateMessageID();
  this.recipent = recipient;
  this.message = message;
  this.messageHash =
  createMessageHash();
  }
  private long generateMessageID(){
   return 1000000L + (long)
  (Math.random()* 9000000L);
  }
  public boolean checkMessageID(){
      return
  String.valueOf(messageID).length() <=10;
   
      public String checkRecipentCell(){
      if (recipent.matches("^\\+27\\d{9}$")){
        return "cell phone number successfully captured";
      } else 
       return "cell phone number is incorrectly formatted or does not contain an internationa code.";
      }
}

public String createMessageHash(){
  String idFirst2 =
   String.valueOf(messageID).substring(0,2);
  String [] words =
    message.trim().split("\\s+");
  String firstWord = [0];
  String lastWord =
     words[words.length -1];
  String hash = idFirst2 + "." + numMessagesSent + "." + firstWord + lastWord;
  return hash.toUpperCase();
}
public String sentMessage(int choice)
{
 switch (choice){
     case 1:
      sentMessages.add(this);
      return "Message successfully sent.";
     case 2:
       return "Press 0 to delete the message";
     case 3:
         storeMessage();
         return "Message successfully stored.";
     default:
         return "Invaild choice.";
 }
}
public void storeMessage(){
 JSONObject messageDetails = new JSONObject();
 messageDetails.put("MessageID, messageID");
 messageDetails.put("MessageHash, messageHash");
 messageDeatils.put("Recipient, recipient");
 messageDetails.put("message", message);
 
 JSONArray messageList = new JSONArray();
 messageList.add(messageDeatails);
 
 try (FileWriter file = new FileWriter("storedMessages.json", true)){
     file.write(messageList.toJSONString());
     file.flush();
 } catch (IOException e){
     e.printStackTrace();
 }
}
public Static String printMessages(){
if (sentMessages.isEmpty()){
return"No messages sent yet.";

StringBuilder sb = new StringBuilder();
for (Message msg: sentMessages){
sb.append("ID:").append(msg.messageID).append("\nHash:").append(msg.messageHash).append("\nTO:").append(msg.recipent).append("\nMessage:")
  .append(msg.message).append("\n----------------------\n");
}
return sb.toString();

public Static int
returnTotalMessages(){
return sentMessages.size();
}
public Static boolean
checkMessageLength(String msg){
return msg.length() <= 250;
public long getMessageID(){ return messageID; }
public String getMessageHash()
        } return messageHash;
}
}






  
   
        
    
}