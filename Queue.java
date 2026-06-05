/* 
Course : CPCS 204 
Name : Turki Abdullah Samman 
University ID : 2338689  
Section : CS8
Name of lab instructor : Waseem Alaqad  
Assignment number :  #3
*/
public class Queue<T> {

    private Node<T> front;
    private Node<T> rear;

    public Queue() {
        this.front = this.rear = null;
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = rear.next;
        }
    }

    public T dequeue() {
        T temp = front.data;
        if (!isEmpty()) {
            if (front.next == null) {
                front = front.next;
                rear = rear.next;
            } else {
                front = front.next;
            }
            return temp;
        }
        return null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public Node<T> peek() {
        if (!isEmpty()) {
            return front;
        }
        return null;
    }
}
