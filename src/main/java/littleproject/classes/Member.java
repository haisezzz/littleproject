package littleproject.classes;

import java.util.UUID;

public class Member {
    private String id;
    private String name;
    private String email;
    private int age;

    public Member(String name, String email, int age) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public Member(String name, int age) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.name = name;
        this.email = "No email provided";
        this.age = age;
    }

    public Member(String id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return String.format("Member ID: %s | Name: %s | Email: %s | Age: %d", 
                             id, name, email, age);
    }

}