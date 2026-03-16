package CLASSES;

public class Ticket implements Comparable<Ticket> {

    String issue;
    int priority;
    String sessionId;
    String status;

    public Ticket(String issue, int priority, String sessionId, String status) {

        this.issue = issue;
        this.priority = priority;
        this.sessionId = sessionId;
        this.status = status;
    }

    public int compareTo(Ticket other) {
        return other.priority - this.priority;
    }
}