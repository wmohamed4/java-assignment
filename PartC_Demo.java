package partc;


public class PartC_Demo {
    public static void main(String[] args) {
        StackLL<String> undo = new StackLL<>();
        undo.push("Typed 'Hello'");
        undo.push("Bold 'Hello'");
        undo.push("Typed 'World'");
        System.out.println("Top of undo stack: " + undo.peek());
        System.out.println("Undo: " + undo.pop());
        System.out.println("Undo: " + undo.pop());
        System.out.println("Undo: " + undo.pop());


        QueueLL<String> queue = new QueueLL<>();
        queue.enqueue("Cust-A");
        queue.enqueue("Cust-B");
        queue.enqueue("Cust-C");
        System.out.println("Serving: " + queue.dequeue());
        System.out.println("Next in line: " + queue.peek());
        System.out.println("Serving: " + queue.dequeue());
        System.out.println("Serving: " + queue.dequeue());
        System.out.println("Queue empty? " + queue.isEmpty());
    }
}