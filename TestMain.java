import parta.Recursion;
import partb.DoublyLinkedList;
import partc.StackLL;
import partc.QueueLL;
import partd.HashTable;

public class TestMain {
    public static void main(String[] args) throws Exception {
        // Part A
        System.out.println("== Part A ==");
        System.out.println("factorial(6) = " + Recursion.factorial(6));
        System.out.println("reverse('Recursion') = " + Recursion.reverse("Recursion"));
        System.out.println("tailSum(5) = " + Recursion.tailSum(5, 0));

        // Part B
        System.out.println("\n== Part B ==");
        DoublyLinkedList<String> list = new DoublyLinkedList<>();
        list.addFirst("B");
        list.addFirst("A");
        list.addLast("C");
        list.insertAt(2, "X");
        list.printForward();
        list.printBackward();
        System.out.println("find('X') = " + list.find("X"));
        list.removeAt(2);
        list.removeFirst();
        list.removeLast();
        list.printForward();

        // Part C
        System.out.println("\n== Part C ==");
        StackLL<Integer> st = new StackLL<>();
        st.push(10); st.push(20); st.push(30);
        System.out.println("Stack peek: " + st.peek());
        System.out.println("Stack pop: " + st.pop());
        System.out.println("Stack pop: " + st.pop());
        System.out.println("Stack pop: " + st.pop());

        QueueLL<String> q = new QueueLL<>();
        q.enqueue("A"); q.enqueue("B"); q.enqueue("C");
        System.out.println("Queue peek: " + q.peek());
        System.out.println("Queue deq: " + q.dequeue());
        System.out.println("Queue deq: " + q.dequeue());
        System.out.println("Queue deq: " + q.dequeue());

        // Part D
        System.out.println("\n== Part D ==");
        HashTable<String,Integer> ht = new HashTable<>(10);
        ht.put("alpha", 1);
        ht.put("beta", 2);
        ht.put("gamma", 3);
        System.out.println("ht.get(beta) = " + ht.get("beta"));
        ht.put("beta", 22); 
        System.out.println("ht.get(beta) = " + ht.get("beta"));
        System.out.println("ht.containsKey(alpha) = " + ht.containsKey("alpha"));
        System.out.println("removed gamma = " + ht.remove("gamma"));
        ht.debugPrint();

        System.out.println("\nAll demos complete.");
    }
}