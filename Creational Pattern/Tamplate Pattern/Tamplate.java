import java.util.*;

// Prototype Interface
interface EmailTemplate extends Cloneable {
    EmailTemplate clone();
    void setContent(String content);
    void send(String to);
}

// Concrete Prototype 1: WelcomeEmail
class WelcomeEmail implements EmailTemplate {
    private String subject;
    private String content;

    public WelcomeEmail() {
        this.subject = "Welcome to TUF+";
        this.content = "Hi there! Thanks for joining us.";
    }

    @Override
    public WelcomeEmail clone() {
        try {
            return (WelcomeEmail) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void send(String to) {
        System.out.println("Sending to " + to + ": [" + subject + "] " + content);
    }
}

// Concrete Prototype 2: DiscountEmail
class DiscountEmail implements EmailTemplate {
    private String subject;
    private String content;

    public DiscountEmail() {
        this.subject = "Special Discount Offer!";
        this.content = "Get 20% off on your next purchase using code SAVE20.";
    }

    @Override
    public DiscountEmail clone() {
        try {
            return (DiscountEmail) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone failed", e);
        }
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void send(String to) {
        System.out.println("Sending to " + to + ": [" + subject + "] " + content);
    }
}

// Template Registry
class EmailTemplateRegistry {
    private static final Map<String, EmailTemplate> templates = new HashMap<>();

    static {
        templates.put("welcome", new WelcomeEmail());
        templates.put("discount", new DiscountEmail());
    }

    public static EmailTemplate getTemplate(String type) {
        EmailTemplate template = templates.get(type);
        if (template == null) {
            throw new IllegalArgumentException("Template type not found: " + type);
        }
        return template.clone();
    }
}

// Driver Code
public class Tamplate {
    public static void main(String[] args) {
        // Using WelcomeEmail template
        EmailTemplate welcomeEmail1 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail1.setContent("Hi Alice, welcome to TUF Premium!");
        welcomeEmail1.send("alice@example.com");

        EmailTemplate welcomeEmail2 = EmailTemplateRegistry.getTemplate("welcome");
        welcomeEmail2.setContent("Hi Bob, thanks for joining!");
        welcomeEmail2.send("bob@example.com");

        // Using DiscountEmail template
        EmailTemplate discountEmail = EmailTemplateRegistry.getTemplate("discount");
        discountEmail.setContent("Hi Charlie, enjoy 30% off this weekend!");
        discountEmail.send("charlie@example.com");
    }
}
