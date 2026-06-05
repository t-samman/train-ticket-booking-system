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
import java.util.Scanner;

public class Main {

    static Scanner scanner;

    public static void main(String[] args) throws FileNotFoundException {
        File inFile = new File("inputFile.txt");
        if (!inFile.exists()) {
            System.out.println("File does not exist");
            System.exit(0);
        }

        scanner = new Scanner(inFile);

        TrainTicketBookingSystem system = new TrainTicketBookingSystem();

        String trainID;
        int capacity;
        String passengerID;
        String name;
        String command;

        while (scanner.hasNext()) {
            command = scanner.next();
            if (command.equalsIgnoreCase("add_train")) {
                trainID = scanner.next();
                capacity = scanner.nextInt();
                system.addTrain(trainID, capacity);
            } else if (command.equalsIgnoreCase("add_passenger")) {
                passengerID = scanner.next();
                name = scanner.next();
                system.addPassenger(passengerID, name);
            } else if (command.equalsIgnoreCase("book")) {
                passengerID = scanner.next();
                system.bookSeat(passengerID);
            } else if (command.equalsIgnoreCase("cancel")) {
                passengerID = scanner.next();
                system.cancelBooking(passengerID);
            } else if (command.equalsIgnoreCase("show_waiting")) {
                system.showWaitingTickets();
            } else if (command.equalsIgnoreCase("show_confirmed")) {
                system.showConfirmedTickets();
            }
        }
        scanner.close();
    }
}
