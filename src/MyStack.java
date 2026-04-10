import java.util.LinkedList;
import java.util.Stack;

public class MyStack {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(24);
        stack.push(22);
        stack.push(77);

        System.out.println(stack.pop());
        System.out.println(stack);

        System.out.println(stack.peek());

        //Searching starts from top , with first index = 1
        System.out.println("24 is present at location :"+stack.search(24));
        System.out.println(stack.search(11)); //returns -1 if not6 present

       System.out.println(stack.capacity());
        stack.setSize(15); // Increase size of stack
        System.out.println(stack.capacity()); // Default capacity is 10 comes from vector , if capacity exceeds
        //incrases by 2x
        System.out.println(stack.size());


        //linkedList as Stack
        LinkedList<Integer> stackImpl = new LinkedList<>();

        stackImpl.addLast(10); // push()
        stackImpl.addLast(20);
        stackImpl.addLast(22);
        stackImpl.addLast(28);
        stackImpl.addLast(11);
        stackImpl.addLast(26);

        stackImpl.removeLast();//pop()
        stackImpl.getLast();//peek()
        stackImpl.clear();



    }
}
