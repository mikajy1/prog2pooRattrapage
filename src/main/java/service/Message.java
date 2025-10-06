import java.time.LocalDateTime;

public class Message {
    private String text;
    private LocalDateTime creationDate;
    private boolean confidential;
    private User author;

    public Message(String text, boolean confidential, User author) {
        this.text = text;
        this.confidential = confidential;
        this.author = author;
        this.creationDate = LocalDateTime.now();
    }

    public String getText() {
        return text;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public boolean isConfidential() {
        return confidential;
    }

    public User getAuthor() {
        return author;
    }
}