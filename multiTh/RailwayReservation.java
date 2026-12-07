class Railway {
    int NoOfSeats = 10;
    synchronized void ticketBooking(int NoOfRequestedSeats) {
        if (NoOfSeats >= NoOfRequestedSeats) {
            System.out.println(NoOfRequestedSeats + " Railway seats booked succesfully");
            NoOfSeats = NoOfSeats - NoOfRequestedSeats;
            System.out.println("No of seats remaining: " + NoOfSeats);
        } else {
            System.out.println("Sorry !!! No seats available");
        }
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Railway railwayObj = new Railway();

        Thread t1 = new Thread(() -> railwayObj.ticketBooking(3));
        Thread t2 = new Thread(() -> railwayObj.ticketBooking(3));
        Thread t3 = new Thread(() -> railwayObj.ticketBooking(5));
        t1.start();
        t2.start();
        t3.start();
    }    
}
