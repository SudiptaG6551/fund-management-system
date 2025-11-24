package model;

public class Member {
    private int id;
    private String name;
    private String contact;
    private double contribution;

    public Member(int id, String name, String contact, double contribution) {
        this.id = id;
        this.name = name;
        this.contact = contact;
        this.contribution = contribution;
    }

    public Member(String name, String contact, double contribution) {
        this.name = name;
        this.contact = contact;
        this.contribution = contribution;
    }

    // --- Getters & Setters ---
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public double getContribution() { return contribution; }
    public void setContribution(double contribution) { this.contribution = contribution; }
}
