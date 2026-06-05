/* 
Course : CPCS 204 
Name : Turki Abdullah Samman 
University ID : 2338689  
Section : CS8
Name of lab instructor : Waseem Alaqad  
Assignment number :  #3
*/
public class Stack<T> {

    private Node<T> top;

    public Stack() {
        this.top = null;
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
    }

    public T pop() {
        if (!isEmpty()) {
            T temp = top.data;
            top = top.next;
            return temp;
        }
        return null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public Node<T> top() {
        if (!isEmpty()) {
            return top;
        }
        return null;
    }
}
