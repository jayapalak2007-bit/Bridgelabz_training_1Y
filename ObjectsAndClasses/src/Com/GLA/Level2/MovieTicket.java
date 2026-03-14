package Com.GLA.Level2;

public class MovieTicket {
    String movieName;
    int seatNumber;
    int price;

    MovieTicket(String movieName, int seatNumber, int price) {
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    void bookTicket(int seat) {
        seatNumber = seat;
        System.out.println("Seat booked: " + seatNumber);
    }

    void displayTicket() {
        System.out.println("Movie Name: " + movieName);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Price: " + price);
    }
}


