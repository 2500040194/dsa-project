package CLASSES;

import java.util.LinkedList;

public class Attendee {

	private int id;
    private String name;
    private String email;

    // LinkedList to store registered sessions
    private LinkedList<String> registeredSessions;

    // Constructor
    public Attendee(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        registeredSessions = new LinkedList<>();
    }

    // Register session
    public void addSession(String sessionId) {
        registeredSessions.add(sessionId);
    }

    // Get ID
    public int getId() {
        return id;
    }

    // Display details
    public void display() {
        System.out.println("Attendee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Sessions: " + registeredSessions);

	}

}
