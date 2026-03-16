package CLASSES;

import java.util.Stack;

public class AdminStack {
	private Stack<String> stack;

    public AdminStack() {
        stack = new Stack<>();
    }

    public void addOperation(String operation) {

        stack.push(operation);
    }

    public void undoOperation() {

        if(!stack.isEmpty())
            System.out.println("Undo: " + stack.pop());
        else
            System.out.println("Nothing to undo");
    }

}
