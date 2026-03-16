package CLASSES;

import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Scanner;

public class EventSphereMain {

    // HashMaps for fast lookup
    private static HashMap<Integer, Attendee> attendeeMap = new HashMap<>();
    private static HashMap<String, Session> sessionMap = new HashMap<>();

    private static HelpDesk helpDesk = new HelpDesk();
    private static AdminStack adminStack = new AdminStack();
    private static CircularCheckIn checkIn = new CircularCheckIn(5);

    private static Scanner scanner = new Scanner(System.in);


    // Register attendee
    public static void registerAttendee() {

        System.out.print("Enter Attendee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        Attendee attendee = new Attendee(id, name, email);

        attendeeMap.put(id, attendee);

        adminStack.addOperation("Registered Attendee " + id);

        System.out.println("Attendee Registered Successfully");
    }


    // Create session
    public static void createSession() {

        System.out.print("Enter Session ID: ");
        String sessionId = scanner.next();
        scanner.nextLine();

        System.out.print("Enter Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Speaker: ");
        String speaker = scanner.nextLine();

        System.out.print("Enter Venue: ");
        String venue = scanner.nextLine();

        Session session = new Session(sessionId, title, speaker, venue);

        sessionMap.put(sessionId, session);

        adminStack.addOperation("Created Session " + sessionId);

        System.out.println("Session Created Successfully");
    }


    // Register attendee for session
    public static void registerForSession() {

        System.out.print("Enter Attendee ID: ");
        int attendeeId = scanner.nextInt();

        System.out.print("Enter Session ID: ");
        String sessionId = scanner.next();

        Attendee attendee = attendeeMap.get(attendeeId);
        Session session = sessionMap.get(sessionId);

        if(attendee == null) {
            System.out.println("Attendee not found");
            return;
        }

        if(session == null) {
            System.out.println("Session not found");
            return;
        }

        session.addParticipant(attendee);

        adminStack.addOperation("Attendee " + attendeeId + " registered for " + sessionId);

        System.out.println("Registration Successful");
    }


    // Search attendee
    public static void searchAttendee() {

        System.out.print("Enter Attendee ID: ");
        int id = scanner.nextInt();

        Attendee attendee = attendeeMap.get(id);

        if(attendee != null)
            attendee.display();
        else
            System.out.println("Attendee not found");
    }


    // Show sessions sorted by popularity
    public static void showSessionsByPopularity() {

        if(sessionMap.isEmpty()) {
            System.out.println("No sessions available");
            return;
        }

        PriorityQueue<Session> pq =
                new PriorityQueue<>((a,b)-> b.getPopularity() - a.getPopularity());

        pq.addAll(sessionMap.values());

        System.out.println("\nSessions sorted by popularity:");

        while(!pq.isEmpty()) {

            Session s = pq.poll();
            s.display();
            System.out.println("-------------------");
        }
    }


    // Add helpdesk ticket
    public static void addHelpDeskTicket() {

        scanner.nextLine();

        System.out.print("Enter Issue: ");
        String issue = scanner.nextLine();

        System.out.print("Enter Priority (1-10): ");
        int priority = scanner.nextInt();

        System.out.print("Enter Session ID: ");
        String sessionId = scanner.next();

        System.out.print("Enter Status (Open/Resolved): ");
        String status = scanner.next();

        helpDesk.addTicket(issue, priority, sessionId, status);
    }


    // Check-in attendee
    public static void checkInAttendee() {

        System.out.print("Enter Attendee ID: ");
        int id = scanner.nextInt();

        checkIn.checkIn(id);
    }


    // NEW FEATURE 1
    // Show attendees by session
    public static void showAttendeesBySession() {

        System.out.print("Enter Session ID: ");
        String sessionId = scanner.next();

        Session session = sessionMap.get(sessionId);

        if(session == null) {
            System.out.println("Session not found");
            return;
        }

        session.showAttendees();
    }


    // NEW FEATURE 2
    // Show tickets by session and status
    public static void showTicketsBySession() {

        System.out.print("Enter Session ID: ");
        String sessionId = scanner.next();

        System.out.print("Enter Status (Open/Resolved): ");
        String status = scanner.next();

        helpDesk.showTicketsBySession(sessionId, status);
    }


    // Menu
    public static void showMenu() {

        while(true) {

            System.out.println("\n====== EventSphere Menu ======");

            System.out.println("1. Register Attendee");
            System.out.println("2. Create Session");
            System.out.println("3. Register for Session");
            System.out.println("4. Search Attendee");
            System.out.println("5. Show Sessions by Popularity");
            System.out.println("6. Add HelpDesk Ticket");
            System.out.println("7. Resolve Ticket");
            System.out.println("8. Check-in Attendee");
            System.out.println("9. Process Check-in");
            System.out.println("10. Undo Operation");
            System.out.println("11. Show Attendees by Session");
            System.out.println("12. Show Tickets by Session and Status");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();

            switch(choice) {

                case 1:
                    registerAttendee();
                    break;

                case 2:
                    createSession();
                    break;

                case 3:
                    registerForSession();
                    break;

                case 4:
                    searchAttendee();
                    break;

                case 5:
                    showSessionsByPopularity();
                    break;

                case 6:
                    addHelpDeskTicket();
                    break;

                case 7:
                    helpDesk.resolveTicket();
                    break;

                case 8:
                    checkInAttendee();
                    break;

                case 9:
                    checkIn.processCheckIn();
                    break;

                case 10:
                    adminStack.undoOperation();
                    break;

                case 11:
                    showAttendeesBySession();
                    break;

                case 12:
                    showTicketsBySession();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }


    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("Welcome to EventSphere System");

        showMenu();
    }
}