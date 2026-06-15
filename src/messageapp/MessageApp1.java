package messageapp;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MessageApp1 {

    @Test 
    public void testSentMessagesArrayPopulated() {
        MessageApp.populateTestData();
        assertEquals("Did you get the cake?", MessageApp.sentMessage[0]);
        assertEquals("It is dinner time!", MessageApp.sentMessage[1]);
    }

    @Test
    public void testDisplayLongestMessage() {
        MessageApp.populateTestData();
        String longest = MessageApp.displayLongestStored();
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest);
    }

    @Test
    public void testSearchByMessageID() {
        MessageApp.populateTestData();
        String result = MessageApp.searchByID("0838884567");
        assertEquals("It is dinner time!", result);
    }

    @Test
    public void testSearchAllByRecipient() {
        MessageApp.populateTestData();
        String result = MessageApp.searchAllByRecipient("+27838884567");
        assertTrue(result.contains("Where are you? You are late!"));
        assertTrue(result.contains("Ok, I am leaving without you."));
    }

    @Test
    public void testDeleteByHash() {
        MessageApp.populateTestData();
        
        String hashToDelete = MessageApp.messageHash[0]; 
        String deleted = MessageApp.deleteByHash(hashToDelete);
        
        assertEquals("Where are you? You are late! I have asked you to be on time.", deleted);
        assertEquals(1, MessageApp.storedCount);
    }
}