/* 
Course : CPCS 204 
Name : Turki Abdullah Samman 
University ID : 2338689  
Section : CS8
Name of lab instructor : Waseem Alaqad  
Assignment number :  #3
*/
public class Ticket {

    private Passenger passenger;
    private Train train;

    public Ticket(Passenger passenger, Train train) {
        this.passenger = passenger;
        this.train = train;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Train getTrain() {
        return train;
    }

  @Override
    public String toString() {
        return String.format("| %-15s | %-15s | %-15s |", passenger.getPassengerID(), passenger.getName(), train.getTrainID());
    }
}
