/* 
Course : CPCS 204 
Name : Turki Abdullah Samman 
University ID : 2338689  
Section : CS8
Name of lab instructor : Waseem Alaqad  
Assignment number :  #3
*/
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class TrainTicketBookingSystem {

    private Queue<Passenger> passengerQueue;
    private Stack<Ticket> confirmedStack;
    private Queue<Ticket> waitingQueue;
    private Train train;
    private PrintWriter outputWriter;

    public TrainTicketBookingSystem() throws FileNotFoundException {
        this.passengerQueue = new Queue<>();
        this.confirmedStack = new Stack<>();
        this.waitingQueue = new Queue<>();
        this.outputWriter = new PrintWriter(new File("outputFile.txt"));
    }

    public void addTrain(String trainID, int capacity) {
        this.train = new Train(trainID, capacity);
        System.out.println("Train " + trainID + " with capacity " + capacity + " has been added.");
        this.outputWriter.println("Train " + trainID + " with capacity " + capacity + " has been added.");
        this.outputWriter.flush();
    }

    public void addPassenger(String passengerID, String name) {
        Passenger passenger = new Passenger(passengerID, name);
        System.out.println("Passenger " + name + " (ID: " + passengerID + ") has been added to the system.");
        this.outputWriter.println("Passenger " + name + " (ID: " + passengerID + ") has been added to the system.");
        this.outputWriter.flush();
        passengerQueue.enqueue(passenger);
    }

    public void bookSeat(String passengerID) {
        Passenger passenger = findPassengerById(passengerID);
        if (passenger != null) {
            String message = train.bookSeat(passenger);
            Ticket ticket = new Ticket(passenger, train);
            if (message.startsWith("Booking")) {
                confirmedStack.push(ticket);
            } else {
                waitingQueue.enqueue(ticket);
            }
            System.out.println(message);
            this.outputWriter.println(message);
        }
        this.outputWriter.flush();
    }

    public void cancelBooking(String passengerID) {
        Passenger passenger = findPassengerById(passengerID);
        Ticket canceled = removePassengerFromConfirmed(passenger);
        if (canceled != null) {
            String message = train.cancelSeat(canceled.getPassenger());
            System.out.println(message);
            this.outputWriter.println(message);
            if (!waitingQueue.isEmpty()) {
                Ticket newTicket = waitingQueue.dequeue();
                Passenger newPassenger = newTicket.getPassenger();
                String booking = train.bookSeat(newPassenger);
                if (booking.startsWith("Booking")) {
                    confirmedStack.push(newTicket);
                } else {
                    waitingQueue.enqueue(newTicket);
                }
                System.out.println(booking);
                this.outputWriter.println(booking);
            }
        }
        this.outputWriter.flush();
    }

    public void showConfirmedTickets() {
        System.out.println("------------------CONFIRMED PASSENGER------------------\n"
                + "| Passenger ID    | Name            | Train ID        |\n"
                + "| --------------- | --------------- | --------------- |");
        this.outputWriter.println("------------------CONFIRMED PASSENGER------------------\n"
                + "| Passenger ID    | Name            | Train ID        |\n"
                + "| --------------- | --------------- | --------------- |");
        Stack<Ticket> tempStack = new Stack<>();
        while (!confirmedStack.isEmpty()) {
            Ticket ticket = confirmedStack.pop();
            System.out.println(ticket);
            this.outputWriter.println(ticket);
            tempStack.push(ticket);
        }
        while (!tempStack.isEmpty()) {
            confirmedStack.push(tempStack.pop());
        }
        this.outputWriter.flush();
    }

    public void showWaitingTickets() {
        System.out.println("------------------WAITING PASSENGER--------------------\n"
                + "| Passenger ID    | Name            | Train ID        |\n"
                + "| --------------- | --------------- | --------------- |");
        this.outputWriter.println("------------------WAITING PASSENGER--------------------\n"
                + "| Passenger ID    | Name            | Train ID        |\n"
                + "| --------------- | --------------- | --------------- |");
        Queue<Ticket> tempQueue = new Queue<>();
        while (!waitingQueue.isEmpty()) {
            Ticket ticket = waitingQueue.dequeue();
            System.out.println(ticket);
            this.outputWriter.println(ticket);
            tempQueue.enqueue(ticket);
        }
        while (!tempQueue.isEmpty()) {
            waitingQueue.enqueue(tempQueue.dequeue());
        }
        this.outputWriter.flush();
    }

    public Passenger findPassengerById(String passengerID) {
        Node<Passenger> current = passengerQueue.peek();
        while (current != null) {
            if (current.data.getPassengerID().equals(passengerID)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public Ticket removePassengerFromConfirmed(Passenger passenger) {
        Stack<Ticket> tempStack = new Stack<>();
        Ticket removed = null;
        while (!confirmedStack.isEmpty()) {
            Ticket ticket = confirmedStack.pop();
            if (ticket.getPassenger().equals(passenger)) {
                removed = ticket;
                break;
            } else {
                tempStack.push(ticket);
            }
        }
        while (!tempStack.isEmpty()) {
            confirmedStack.push(tempStack.pop());
        }
        return removed;
    }
}
