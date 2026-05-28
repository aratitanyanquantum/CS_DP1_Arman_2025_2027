package lesson_18_4_26.homework;

public class Homework1 {
    public static void main() {
        Flight cx619 = new Flight ("CX 619", 280) ;
        Flight aa6914 = new Flight ("AA 6914", 266);
        Flight ek89 = new Flight ("EK 89", 354) ;
        Ticket jordan = new Ticket ("Jordan Deckard") ;
        cx619.addTicket (new Ticket ("Taylor Ripley") );
        cx619.addTicket (jordan);
        cx619.addTicket (new Ticket ("Casey Neo"));
        aa6914.addTicket (new Ticket ("Cameron Quaid") );
        aa6914.addTicket (new Ticket ("Phoenix Andor") );
        cx619.printPassengerList () ;
        System.out.println(cx619.getSeatsAvailable());
        cx619.removeTicket (jordan);
        cx619.printPassengerList ();
        System.out.println(cx619.getSeatsAvailable());
    }

}
class Ticket{
    private String name;

    Ticket(String name){
        this.name=name;
    }
    String getName() {
        return name;
    }
}
class Flight{
    private String flightNumber;
    private int capacity;
    private Ticket []tickets;
    private int ticketsSold;


    Flight (String flightNumber,int capacity){
        this.flightNumber=flightNumber;
        this.capacity=capacity;
        this.ticketsSold=0;
        this.tickets=new Ticket[capacity];
    }
    void addTicket(Ticket ticket){
        if  (ticketsSold<capacity){
            tickets[ticketsSold]=ticket;
            ticketsSold++;

        }
        else System.out.println("No spare capacity");
    }
    void removeTicket(Ticket ticket){
        if (ticketsSold>0){
            int index = -1;
            for (int i = 0; i < ticketsSold; i++) {
                if (tickets[i].getName().equals(ticket.getName())) {
                    index = i;
                    break;
                }
            }
            if (index == -1){
                System.out.println("No such ticket");
                return;
            }
            else {
                Ticket[] newTickets = new Ticket[ticketsSold - 1];
                for (int i = 0; i < index; i++) {
                    newTickets[i] = tickets[i];
                }
                for (int i = index; i < ticketsSold - 1; i++) {
                    newTickets[i] = tickets[i + 1];
                }
                tickets = newTickets;
                ticketsSold--;
            }
        }
        else {
            System.out.println("No tickets assigned to this flight");
        }
    }
    int getSeatsAvailable(){
        return capacity - ticketsSold;
    }
    void printPassengerList(){
        if (this.tickets==null){
            System.out.println("Null");
        }
        else {
            System.out.println("Flight "+this.flightNumber+" has passengers:");
            for (int i=0;i<ticketsSold;i++){
                System.out.println(tickets[i].getName());
            }
        }
    }

}
