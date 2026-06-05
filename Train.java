/* 
Course : CPCS 204 
Name : Turki Abdullah Samman 
University ID : 2338689  
Section : CS8
Name of lab instructor : Waseem Alaqad  
Assignment number :  #3
*/
public class Train {

    private String trainID;
    private int capacity;
    private int availableSeats;

    public Train(String trainID, int capacity) {
        this.trainID = trainID;
        this.capacity = capacity;
        this.availableSeats = capacity;
    }

    public String getTrainID() {
        return trainID;
    }

    public String bookSeat(Passenger passenger) {
        if (availableSeats > 0) {
            availableSeats--;
            return "Booking confirmed for Passenger " + passenger.getName() + " (ID: " + passenger.getPassengerID() + ")";
        } else {
            return "No seats for " + passenger.getName() + " (ID: " + passenger.getPassengerID() + "), added to waiting list.";
        }
    }

    public String cancelSeat(Passenger passenger) {
        availableSeats++;
        return "Booking cancelled for Passenger " + passenger.getName() + " (ID: " + passenger.getPassengerID() + ")";
    }
}
