import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class PublicationTest {

    @Test
    void testPublicationCreationWithRegisteredUser() {
        RegisteredUser user = new RegisteredUser("user1", "John", "Doe", "john@example.com");
        Publication publication = new Publication("pub1", user);

        assertEquals("pub1", publication.getId());
        assertEquals(user, publication.getOwner());
        assertTrue(publication.getMessages().isEmpty());
    }

    @Test
    void testAddMessagesWithAnonymousUsers() {
        RegisteredUser owner = new RegisteredUser("owner1", "Alice", "Smith", "alice@example.com");
        Publication publication = new Publication("pub2", owner);

        AnonymousUser anon1 = new AnonymousUser("anon123");
        AnonymousUser anon2 = new AnonymousUser("anon456");
        RegisteredUser regUser = new RegisteredUser("user2", "Bob", "Johnson", "bob@example.com");

        Message message1 = new Message("Hello world", false, anon1);
        Message message2 = new Message("Confidential info", true, anon2);
        Message message3 = new Message("Regular message", false, regUser);
        Message message4 = new Message("Another message", false, owner);

        publication.addMessage(message1);
        publication.addMessage(message2);
        publication.addMessage(message3);
        publication.addMessage(message4);

        List<Message> messages = publication.getMessages();
        assertEquals(4, messages.size());
        assertEquals("Hello world", messages.get(0).getText());
        assertTrue(messages.get(1).isConfidential());
        assertEquals(regUser, messages.get(2).getAuthor());
    }

    @Test
    void testDisplayMessageAuthors() {
        RegisteredUser owner = new RegisteredUser("owner2", "Carol", "Wilson", "carol@example.com");
        Publication publication = new Publication("pub3", owner);

        AnonymousUser anon = new AnonymousUser("anon999");
        RegisteredUser otherUser = new RegisteredUser("user3", "David", "Brown", "david@example.com");

        Message message1 = new Message("Test message 1", false, anon);
        Message message2 = new Message("Test message 2", false, otherUser);
        Message message3 = new Message("Test message 3", false, owner);

        publication.addMessage(message1);
        publication.addMessage(message2);
        publication.addMessage(message3);

        System.out.println("Displaying message authors:");
        publication.displayMessageAuthors();
    }
}