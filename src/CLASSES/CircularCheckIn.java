package CLASSES;

public class CircularCheckIn {
	 private int queue[];
	    private int front;
	    private int rear;
	    private int size;
	    private int capacity;

	    public CircularCheckIn(int capacity) {

	        this.capacity = capacity;

	        queue = new int[capacity];

	        front = 0;
	        rear = 0;
	        size = 0;
	    }

	    public void checkIn(int attendeeId) {

	        if(size == capacity) {

	            System.out.println("Check-in Full");
	            return;
	        }

	        queue[rear] = attendeeId;

	        rear = (rear + 1) % capacity;

	        size++;

	        System.out.println("Checked in successfully");
	    }

	    public void processCheckIn() {

	        if(size == 0) {

	            System.out.println("No Check-ins");
	            return;
	        }

	        System.out.println("Processed Attendee ID: " + queue[front]);

	        front = (front + 1) % capacity;

	        size--;
	    }

}
