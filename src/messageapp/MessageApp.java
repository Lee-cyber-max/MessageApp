package messageapp;
import java.util.Scanner;

public class MessageApp {
    
    static String[] sentMessage = new String[100];
    static String[] disregardedMessages = new String[100];
    static String[] storedMessages = new String[100];
    static String[] messageHash = new String[100];
    static String[] messageID = new String[100];

    static int sentCount = 0;
    static int disregardedCount = 0;
    static int storedCount = 0;

    public static void main(String[] args) {
        populateTestData(); 

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Send Message");
            System.out.println("2. View Sent Messages");
            System.out.println("3. View Disregarded Messages");
            System.out.println("4. Stored Messages"); 
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 4: storedMessagesMenu(sc); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Option coming in Part 1 & 2");
            }
        } while(choice!= 0);
    }

    static void populateTestData() {
        addMessage("Sent", "+27834557896", "Did you get the cake?");
        addMessage("Stored", "+27838884567", "Where are you? You are late! I have asked you to be on time.");
        addMessage("Disregard", "+27834484567", "Yohoooo, I am at your gate.");
        addMessage("Sent", "0838884567", "It is dinner time!");
        addMessage("Stored", "+27838884567", "Ok, I am leaving without you.");
    }

    static void addMessage(String flag, String id, String msg) {
        String hash = String.valueOf(msg.hashCode()); 
        if(flag.equals("Sent")) {
            sentMessage[sentCount] = msg;
            messageID[sentCount] = id;
            messageHash[sentCount] = hash;
            sentCount++;
        } else if(flag.equals("Stored")) {
            storedMessages[storedCount] = msg;
            messageID[storedCount] = id;
            messageHash[storedCount] = hash;
            storedCount++;
        } else if(flag.equals("Disregard")) {
            disregardedMessages[disregardedCount] = msg;
            messageID[disregardedCount] = id;
            messageHash[disregardedCount] = hash;
            disregardedCount++;
        }
    }

    
    static void storedMessagesMenu(Scanner sc) {
        int choice;
        do {
            System.out.println("\n--- STORED MESSAGES MENU ---");
            System.out.println("a. Display all stored messages");
            System.out.println("b. Display longest stored message");
            System.out.println("c. Search by Message ID");
            System.out.println("d. Search all messages for recipient");
            System.out.println("e. Delete message by hash");
            System.out.println("f. Display full report");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");
            choice = sc.nextLine().charAt(0);

            switch(choice) {
                case 'a': displayAllStored(); break;
                case 'b': displayLongestStored(); break;
                case 'c': searchByID(sc); break;
                case 'd': searchByRecipient(sc); break;
                case 'e': deleteByHash(sc); break;
                case 'f': displayReport(); break;
            }
        } while(choice!= '0');
    }

   
    static void displayAllStored() {
        System.out.println("\n--- All Stored Messages ---");
        for(int i = 0; i < storedCount; i++) {
            System.out.println("ID: " + messageID[i] + " | Message: " + storedMessages[i]);
        }
    }

   
    static String displayLongestStored() {
        if(storedCount == 0) return "No stored messages";
        int maxLen = 0;
        int maxIndex = 0;
        for(int i = 0; i < storedCount; i++) {
            if(storedMessages[i].length() > maxLen) {
                maxLen = storedMessages[i].length();
                maxIndex = i;
            }
        }
        System.out.println("\nLongest message: " + storedMessages[maxIndex]);
        return storedMessages[maxIndex];
    }

    
    static String searchByID(String searchID) {
        for(int i = 0; i < storedCount; i++) {
            if(messageID[i].equals(searchID)) {
                System.out.println("Recipient: " + messageID[i] + " | Message: " + storedMessages[i]);
                return storedMessages[i];
            }
        }
        return "Message ID not found";
    }
    static void searchByID(Scanner sc) {
        System.out.print("Enter Message ID to search: ");
        String id = sc.nextLine();
        searchByID(id);
    }

    
    static String searchAllByRecipient(String recipient) {
        String result = "";
        System.out.println("\n--- Messages for " + recipient + " ---");
        for(int i = 0; i < sentCount; i++) {
            if(messageID[i].equals(recipient))
                result += sentMessage[i] + " ";
        }
        for(int i = 0; i < storedCount; i++) {
            if(messageID[i].equals(recipient))
                result += storedMessages[i] + " ";
        }
        System.out.println(result.trim());
        return result.trim();
    }
    static void searchByRecipient(Scanner sc) {
        System.out.print("Enter recipient number: ");
        String rec = sc.nextLine();
        searchAllByRecipient(rec);
    }

    
    static String deleteByHash(String hash) {
        for(int i = 0; i < storedCount; i++) {
            if(messageHash[i].equals(hash)) {
                String deletedMsg = storedMessages[i];
                // Shift left
                for(int j = i; j < storedCount - 1; j++) {
                    storedMessages[j] = storedMessages[j+1];
                    messageID[j] = messageID[j+1];
                    messageHash[j] = messageHash[j+1];
                }
                storedCount--;
                System.out.println("Message: \"" + deletedMsg + "\" successfully deleted.");
                return deletedMsg;
            }
        }
        return "Hash not found";
    }
    static void deleteByHash(Scanner sc) {
        System.out.print("Enter message hash to delete: ");
        String hash = sc.nextLine();
        deleteByHash(hash);
    }

    
    static void displayReport() {
        System.out.println("\n--- FULL MESSAGE REPORT ---");
        System.out.println("SENT MESSAGES:");
        for(int i = 0; i < sentCount; i++) {
            System.out.println("Hash: " + messageHash[i] + " | Recipient: " + messageID[i] + " | " + sentMessage[i]);
        }
        System.out.println("\nSTORED MESSAGES:");
        for(int i = 0; i < storedCount; i++) {
            System.out.println("Hash: " + messageHash[i] + " | Recipient: " + messageID[i] + " | " + storedMessages[i]);
        }
        System.out.println("\nDISREGARDED MESSAGES:");
        for(int i = 0; i < disregardedCount; i++) {
            System.out.println("Hash: " + messageHash[i] + " | Recipient: " + messageID[i] + " | " + disregardedMessages[i]);
        }
    }
}
