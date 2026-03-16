package CLASSES;

import java.util.*;

public class HelpDesk {

    private Queue<Ticket> normalQueue;
    private PriorityQueue<Ticket> vipQueue;

    private List<Ticket> allTickets;

    public HelpDesk() {

        normalQueue = new LinkedList<>();
        vipQueue = new PriorityQueue<>();
        allTickets = new ArrayList<>();
    }

    public void addTicket(String issue, int priority, String sessionId, String status) {

        Ticket ticket = new Ticket(issue, priority, sessionId, status);

        allTickets.add(ticket);

        if(priority > 5)
            vipQueue.add(ticket);
        else
            normalQueue.add(ticket);

        System.out.println("Ticket Added");
    }

    public void resolveTicket() {

        if(!vipQueue.isEmpty()) {
            Ticket t = vipQueue.poll();
            t.status = "Resolved";
            System.out.println("Resolved VIP Ticket: " + t.issue);
        }
        else if(!normalQueue.isEmpty()) {
            Ticket t = normalQueue.poll();
            t.status = "Resolved";
            System.out.println("Resolved Normal Ticket: " + t.issue);
        }
        else {
            System.out.println("No Tickets");
        }
    }

    // NEW FEATURE
    // Show tickets by session and status
    public void showTicketsBySession(String sessionId, String status) {

        boolean found = false;

        for(Ticket t : allTickets) {

            if(t.sessionId.equals(sessionId) && t.status.equalsIgnoreCase(status)) {

                System.out.println("Issue: " + t.issue +
                        " | Priority: " + t.priority +
                        " | Status: " + t.status);

                found = true;
            }
        }

        if(!found)
            System.out.println("No tickets found for this session and status");
    }
}