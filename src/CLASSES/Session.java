package CLASSES;

import java.util.LinkedList;

public class Session {
	 private String sessionId;
	    private String title;
	    private String speaker;
	    private String venue;

	    // LinkedList of participants
	    private LinkedList<Attendee> participants;

	    public Session(String sessionId, String title, String speaker, String venue) {

	        this.sessionId = sessionId;
	        this.title = title;
	        this.speaker = speaker;
	        this.venue = venue;

	        participants = new LinkedList<>();
	    }

	    // Add participant
	    public void addParticipant(Attendee attendee) {

	        participants.add(attendee);
	        attendee.addSession(sessionId);
	    }

	    // Get popularity
	    public int getPopularity() {
	        return participants.size();
	    }

	    public String getSessionId() {
	        return sessionId;
	    }
	    
	    public void showAttendees() {

	        if(participants.isEmpty()) {
	            System.out.println("No attendees registered for this session");
	            return;
	        }

	        System.out.println("Attendees for Session: " + sessionId);

	        for(Attendee a : participants) {
	            System.out.println("Attendee ID: " + a.getId());
	        }
	    }

	    // Display session
	    public void display() {

	        System.out.println("Session ID: " + sessionId);
	        System.out.println("Title: " + title);
	        System.out.println("Speaker: " + speaker);
	        System.out.println("Venue: " + venue);
	        System.out.println("Participants: " + participants.size());
	    }

}
