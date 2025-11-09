package module2;
import java.util.*;
public class Person {
    private String name;
    private int age;
    private String email;
    private Random random = new Random();
    // getter and setter methods
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
            
        }
        this.name = name;
    }
    public String getName() {
        return name;
    } 
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be between 0 and 150");
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
    public String generateEmail(String domain) {
        if (name == null || name.isEmpty()) {
            throw new IllegalStateException("Name must be set before generating email");
        }
        if (domain == null || domain.isEmpty()) {
            throw new IllegalArgumentException("Domain cannot be null or empty");
        }
        int num= random.nextInt(1000);
        return name.toLowerCase().replaceAll(" ", ".") + num + "@" + domain;
    }
    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if(!email.contains("@")) {
            throw new IllegalArgumentException("Email must contain '@'");
        }
        this.email = email;
    }
    public String getEmail() {
        return email;
    }
    public static void main(String[] args) {
        Person p = new Person();
        p.setName("John Doe");
        p.setAge(30);
        String email = p.generateEmail("example.com");
        p.setEmail(email);
        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
        System.out.println("Email: " + p.getEmail());
    }
}
