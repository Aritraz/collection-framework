

public class ActualLinkedListImpl{
    public static void main(String[] args) {
        //Single Linked List

        Node nodeTwo = new Node();
        nodeTwo.setValue(2);
        nodeTwo.setNode(null);

        Node nodeOne = new Node();
        nodeOne.setValue(1);
        nodeOne.setNode(nodeTwo);

    }


}


//This is a single element of a linked list
class Node
{
    int value;
    Node node;

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public Node(int value, Node node) {
        this.value = value;
        this.node = node;
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", node=" + node +
                '}';
    }

    public Node()
    {

    }
}
