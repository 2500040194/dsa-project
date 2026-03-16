package CLASSES;

public class Venue {
	 private String venueId;
	    private String venueName;
	    private int seats[];

	    public Venue(String venueId, String venueName, int capacity) {

	        this.venueId = venueId;
	        this.venueName = venueName;

	        // Array for seats
	        seats = new int[capacity];
	    }

	    public void display() {

	        System.out.println("Venue ID: " + venueId);
	        System.out.println("Venue Name: " + venueName);
	        System.out.println("Capacity: " + seats.length);
	    }
}
