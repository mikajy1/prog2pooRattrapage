import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class Publication {
    private String id;
    private User owner;
    private List<Message> messages;

    public Publication(String id, User owner) {
        this.id = id;
        this.owner = owner;
        this.messages = new ArrayList<>();
    }

    public void addMessage(Message message) {
        messages.add(message);
    }

    public void displayMessageAuthors() {
        Set<User> authors = new HashSet<>();
        authors.add(owner);

        for (Message message : messages) {
            authors.add(message.getAuthor());
        }

        for (User author : authors) {
            author.displayInfo();
        }
    }

    public String getId() {
        return id;
    }

    public User getOwner() {
        return owner;
    }

    public List<Message> getMessages() {
        return new ArrayList<>(messages);
    }
}