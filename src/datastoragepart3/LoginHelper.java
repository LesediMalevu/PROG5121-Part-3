/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datastoragepart3;

import java.util.ArrayList; 
import java.util.HashSet; 
import java.util.Random; 
import javax.swing.JOptionPane;
/**
 *
 * @author RC_Student_Lab
 */
class LoginHelper {
     String registeredUser; 
     String registeredPassword; 
     String registeredCellphoneNumber; 
    ArrayList<String> disregardMessage = new ArrayList<String>(); 
    ArrayList<String> storeMessage = new ArrayList<String>(); 
    ArrayList<String> sentMessage = new ArrayList<String>(); 
    ArrayList<String> recipientPhone = new ArrayList<String>(); 
    ArrayList<String> hashID = new ArrayList<String>(); 
    ArrayList<String>uniqueMessageID = new ArrayList<>(); 
    Random random = new Random(); 


    public boolean userNameCheck(String username){ 
       if(username.contains("_") && username.length() <= 5) { 
          return true; 
       }else{ 
         JOptionPane.showMessageDialog(null,"Username is not correctly formatted, please ensure that your username " + "contains an underscore and is no more than five characters in length."); 
           return false; 
       }    
    } 

     
    public boolean passwordCheck(String password){ 
     if(password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*_+=-])(?=\\S+$).{8,}$")) { 
       return true;    
     }else{ 
           JOptionPane.showMessageDialog(null,"Password is not correctly formatted, please ensure that the password " + "contains at least eight characters, a capital letter, a number, and a special character."); 
       return false; 
     }    
    } 

     
    public boolean cellphoneNumberCheck(String cellphoneNumber){ 
     if(cellphoneNumber.matches("^(\\+27|0)[6-8][0-9]{8}$")){ 
         return true; 
     }else{ 
         JOptionPane.showMessageDialog(null,"Cell number is incorrectly formatted or does not contain an international code, " + "please correct the number and try again."); 
         return false; 
     }    
    } 

     
   public void Registration(){ 
      String userName; 
      String userPassword; 
      String userCellphoneNumber; 
      String firstName; 
      String lastName; 

      do{ 
        firstName = JOptionPane.showInputDialog("Enter your first name:"); 
        if (firstName == null || firstName.trim().isEmpty()) { 
            JOptionPane.showMessageDialog(null, "First name cannot be empty."); 
        } 
    } while (firstName == null || firstName.trim().isEmpty()); 

 
    // --- Ask for last name --- 
    do { 
        lastName = JOptionPane.showInputDialog("Enter your last name:"); 
        if (lastName == null || lastName.trim().isEmpty()) { 
            JOptionPane.showMessageDialog(null, "Last name cannot be empty."); 
        } 
    } while (lastName == null || lastName.trim().isEmpty()); 

 
      do{ 
         userName = JOptionPane.showInputDialog("Enter your username:"); 
         if (userName ==null){ 
             return; 
         } 

         if (!userNameCheck(userName)) { 
             JOptionPane.showMessageDialog(null, "Invalid username"); 
         } 

          
      }while (!userNameCheck(userName)); 
      registeredUser = userName; 

      // a loop for password 
        do { 
            userPassword = JOptionPane.showInputDialog("Enter your password:"); 
            if (userPassword == null) { 
                return; 
            } 

            if (!passwordCheck(userPassword)) { 
                JOptionPane.showMessageDialog(null, "Weak password"); 
            } 

        } while (!passwordCheck(userPassword));
        registeredPassword = userPassword; 

 
     //a loop for cellphone 
           userCellphoneNumber = JOptionPane.showInputDialog("Enter your cellphone number"); 
      if (userCellphoneNumber ==null){ 
             return; 
      } 

      while (!cellphoneNumberCheck(userCellphoneNumber)) { 
          JOptionPane.showMessageDialog(null, "Invalid cellphone number"); 
          userCellphoneNumber = JOptionPane.showInputDialog("Re-enter cellphone:"); 
      } 
      registeredCellphoneNumber = userCellphoneNumber; 
   }  
    

    public void Login(){ 

        if(registeredUser == null && registeredPassword == null){ 
            JOptionPane.showMessageDialog(null, "You need to register before you login"); 
            return; 
        } 

         
        String userName = JOptionPane.showInputDialog("Enter your username to login!"); 
        String userPassword = JOptionPane.showInputDialog("Enter your password to login!"); 

        if(userName.equals(registeredUser) && userPassword.equals(registeredPassword)){ 
              String input = JOptionPane.showInputDialog("Welcome to the App!\n\n" 
                                                 + "1. Send message\n" 
                                                 + "2. Coming soon\n" 
                                                 + "3. Exit\n\n" 
                                                 + "Enter a number to choose an option:"); 
        int choice; 

        try { 
            choice = Integer.parseInt(input); 
        } catch (NumberFormatException e) { 
            JOptionPane.showMessageDialog(null, "Invalid input. Please enter a number."); 
            return; 
        } 

 
        switch (choice) { 
            case 1 -> sendMessage(); 
            case 2 -> JOptionPane.showMessageDialog(null, "Coming soon"); 
            case 3 -> System.exit(0); 
            default -> JOptionPane.showMessageDialog(null, "Invalid choice. Please enter 1, 2, or 3."); 
            } 
        }else{ 
            JOptionPane.showMessageDialog(null, "Your credintials are incorrect" ); 
        } 
   } 

     
    public void sendMessage() { //start of method
        
        String recipientNumber; 
            do { 
                recipientNumber = JOptionPane.showInputDialog("Enter recipient number:"); 
                if (recipientNumber == null) return; 
                if (!cellphoneNumberCheck(recipientNumber)) { 
                    JOptionPane.showMessageDialog(null, "Invalid recipient number."); 
                } 
            } while (!cellphoneNumberCheck(recipientNumber)); 
 
            String messageNumber = JOptionPane.showInputDialog("How many messages do you want to send?"); 
            if (messageNumber == null) 
                return; 

            try { 
                int messageCount = Integer.parseInt(messageNumber); 
                for (int i = 0; i < messageCount; i++) { 

                    String message; 
                    do { 
                        message = JOptionPane.showInputDialog( 
                            String.format("Enter your message (%d of %d, max 250 characters):", i + 1, messageCount)); 
                        if (message == null) 
                            return;

                        if (message.length() > 250) { 
                            JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters."); 
                        } 
                    } while (message.length() > 250); 

                    int action = 0; 
                    do { 
                        String input = JOptionPane.showInputDialog("What do you want to do with this message?\n" + "1. Send\n" + "2. Store\n" + "3. Disregard");
                        if (input == null) return; 

                        try { 
                            action = Integer.parseInt(input); 
                        } catch (NumberFormatException e) { 
                            JOptionPane.showMessageDialog(null, "Please enter a valid number (1, 2, or 3)."); 
                            continue; 
                        } 

                        if (action < 1 || action > 3) { 
                            JOptionPane.showMessageDialog(null, "Invalid choice. Enter 1, 2, or 3."); 
                        } 
                    } while (action < 1 || action > 3); 

                    String id = checkMessageId(); 

                    switch (action) { 
                        case 1 -> { // Send 
                            sentMessage.add(message); 
                            uniqueMessageID.add(id); 
                            recipientPhone.add(recipientNumber); 

                            int number = sentMessage.size(); 
                            String hash = createMessageHash(id, number, message); 
                            hashID.add(hash); 

                            JOptionPane.showMessageDialog(null, "Message sent successfully!\n" + "Message ID: " + id + "\n" + "Hash ID: " + hash + "\n" + "Message: " + message.toUpperCase()); 
                        } 
                        case 2 -> { // Store 
                            storeMessage.add(message); 
                            JOptionPane.showMessageDialog(null, "Message stored successfully!"); 
                        } 
                        case 3 -> { // Disregard 
                            disregardMessage.add(message); 
                            JOptionPane.showMessageDialog(null, "Message disregarded."); 
                    }
                        default -> {
                            return;
                        }
                } 
            } 


        } catch (NumberFormatException e) { 
            JOptionPane.showMessageDialog(null, "Please enter a valid number for message count.", "Error", JOptionPane.ERROR_MESSAGE);
            return; 
        } 

        printMessages(); 
        JOptionPane.showMessageDialog(null, "Total messages sent: " + returnTotalMessages());
    } //end of method

     
    public String checkMessageId() { 
        String Id; 

        do{ 
            int firstNum = 1 + random.nextInt(9); 
            int remainingNum = random.nextInt(1_000_000_000); 
            Id = firstNum + String.format("%9d", remainingNum); 
        }while(uniqueMessageID.contains(Id)); 
        
        return Id; 
    } 

    public String createMessageHash(String messageId, int messageNum, String message) { 
    String[] words = message.trim().split("\\s+"); 
    String firstWord = words[0]; 
    String lastWord = words[words.length - 1]; 
    return (messageId.substring(0, 2) + ":" + messageNum + ":" + firstWord + lastWord).toUpperCase();
} 

    public int returnTotalMessages(){  
        return sentMessage.size();
    } 

public void printMessages() {
    if (sentMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No message was sent.");
        return;
    }

    // Find the longest message
    String longest = sentMessage.get(0);
    int longestIndex = 0;

    for (int i = 1; i < sentMessage.size(); i++) {
        if (sentMessage.get(i).length() > longest.length()) {
            longest = sentMessage.get(i);
            longestIndex = i;
        }
    }

    StringBuilder display = new StringBuilder("*** LONGEST MESSAGE ***\n");
    display.append("Message: ").append(longestIndex + 1).append("\n")
           .append("Message HASHID: ").append(hashID.get(longestIndex)).append("\n")
           .append("Message ID: ").append(uniqueMessageID.get(longestIndex)).append("\n")
           .append("Message content: ").append(longest).append("\n")
           .append("Recipient: ").append(recipientPhone.get(longestIndex)).append("\n\n");

    display.append("*** ALL SENT MESSAGES ***\n");
    for (int i = 0; i < sentMessage.size(); i++) {
        display.append("Message: ").append(i + 1).append("\n")
               .append("Message HASHID: ").append(hashID.get(i)).append("\n")
               .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
               .append("Message content: ").append(sentMessage.get(i)).append("\n")
               .append("Recipient: ").append(recipientPhone.get(i)).append("\n\n");
    }

    JOptionPane.showMessageDialog(null, display.toString());
}

    

    //part3
    public void messageManagement(){
        String [] options = {"Search Id", "Delete by Hash", "Show all sent message", "Search by Recipient"};
        int action = JOptionPane.showOptionDialog(null, "Message management", "Management", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
        
        switch (action) {
            case 0 ->
                searchById();
            case 1 ->
                deleteMessageByHash();
            case 2 ->
                printMessages();
            case 3 ->
                searchMessagesByRecipient();

        }
    }
    
    public void searchById() {
        if (uniqueMessageID.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No unique ID to search");
            return;
        }
        
        String uniqueId = JOptionPane.showInputDialog(null, "Enter a unique ID you would like to search:");
        if (uniqueId == null) {
            return;
        }
        
        int id = uniqueMessageID.indexOf(uniqueId);
        if   (id == -1){
               JOptionPane.showMessageDialog(null, "The position is not define");
               return;
        }
        
        StringBuilder display = new StringBuilder("\n*** MESSAGE DETAILS ***\n ");
        
        display.append ("Message: ").append(id).append(":\n");
        display.append ("Message HASHID: ").append(hashID.get(id)).append("\n");
        display.append ("Message ID: ").append(uniqueMessageID.get(id)).append("\n");
        display.append ("Message content: ").append(sentMessage.get(id)).append("\n");
        display.append ("Recipient: ").append(recipientPhone.get (id)).append("\n");
        
        JOptionPane.showMessageDialog(null, display.toString());
    } 

    
    public void deleteMessageByHash() {
    if (hashID.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages available to delete.");
        return;
    }

    String hash = JOptionPane.showInputDialog("Enter the Hash ID of the message to delete:");
    if (hash == null || hash.trim().isEmpty()) {
        return; // User canceled
    }

    int index = hashID.indexOf(hash);
    if (index != -1) {
        // Show confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(null,
                "Are you sure you want to delete this message?\n\n" +
                "Message content: " + sentMessage.get(index),
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Optionally, store in disregardMessage before deletion
            disregardMessage.add(sentMessage.get(index));

            // Remove all corresponding data
            sentMessage.remove(index);
            recipientPhone.remove(index);
            uniqueMessageID.remove(index);
            hashID.remove(index);

            JOptionPane.showMessageDialog(null, "Message successfully deleted!");
        } else {
            JOptionPane.showMessageDialog(null, "Deletion canceled.");
        }
    } else {
        JOptionPane.showMessageDialog(null, "No message found with the specified Hash ID.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    
    public void searchMessage(String keyword) {
    boolean found = false;
    keyword = keyword.toLowerCase();

    System.out.println("\nSearch Results:");

    for (String msg : sentMessage) {
        if (msg == null) continue;

        if (msg.toLowerCase().contains(keyword)) {
            System.out.println("- " + msg);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No sent message found containing: " + keyword);
    }
}

    
    public void searchMessagesByRecipient() {
    if (sentMessage.isEmpty()) {
        JOptionPane.showMessageDialog(null, "No messages have been sent yet.");
        return;
    }

    String recipient = JOptionPane.showInputDialog("Enter the recipient number to search for:");
    if (recipient == null || recipient.trim().isEmpty()) {
        return;
    }

    StringBuilder results = new StringBuilder("*** MESSAGES TO " + recipient + " ***\n");
    boolean found = false;

    for (int i = 0; i < sentMessage.size(); i++) {
        if (recipientPhone.get(i).equals(recipient)) {
            results.append("Message: ").append(i + 1).append("\n")
                   .append("Message HASHID: ").append(hashID.get(i)).append("\n")
                   .append("Message ID: ").append(uniqueMessageID.get(i)).append("\n")
                   .append("Message content: ").append(sentMessage.get(i)).append("\n\n");
            found = true;
        }
    }

    if (!found) {
        JOptionPane.showMessageDialog(null, "No messages found for recipient: " + recipient);
    } else {
        JOptionPane.showMessageDialog(null, results.toString());
    }
}
}//end of class