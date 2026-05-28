package lesson_8_5_26.homework;

public class HotelProblem {
    public static void main() {

    }

}
class Client {
    private int customerID;
    private String name;
    private Dates arrive;
    private Dates leave;
    private Room bedroom;
    public Client() {}
    public Client(int id, String c, Dates dateIn, Dates dateOut, Room r) { setCustomerID(id);
        setName(c);
        setArrive(dateIn);
        setLeave(dateOut);
        setBedroom(r);
    }
    public void setCustomerID(int id) {customerID = id;}
    public void setName(String c) {name = c;}
    public void setArrive(Dates dateIn) {arrive = dateIn;}
    public void setLeave(Dates dateOut) {leave = dateOut;}
    public void setBedroom(Room r) {bedroom = r;}
    public int getCustomerID() {return customerID;}
    public String getName() {return name;}
    public Dates getArrive() {return arrive;}
    public Dates getLeave() {return leave;}
    public Room getBedroom() {return bedroom;}

    public static int[] findRooms(Room r[]){
        int[] availableRooms=new int[100];
        int count=0;
        int j=0;
        for(int i=0;i<r.length;i++)
        {
            if (r[i].getBeds()==2 && r[i].isEmpty()==true)
            {
                count++;
                availableRooms[j]=i;
                j++;
            }
        }
        return availableRooms;
    }
    public void bill(){
        int totalNightsSpent=Dates.StayDays(getArrive(), getLeave());
        double totalCost=totalNightsSpent*getBedroom().getPrice();

        System.out.println("Name: "+getName());
        System.out.println("Room number: "+getBedroom().getRoomNumber());
        System.out.println("Arrival date: "+getArrive());
        System.out.println("Leave date: "+getLeave());
        System.out.println("Total nights spent: "+totalNightsSpent);
        System.out.println("Total cost: "+totalCost);
    }


}
class Dates {
    private int day;
    private int month;
    private int year;
    public Dates(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public int getDay() {return day;}
    public int getMonth() {return month;}
    public int getYear() {return year;}
    public static int StayDays(Dates x, Dates y){
        if (x.year==y.year){
            if (x.month==y.month){
                return y.day-x.day;
            }
            else {
                return y.day-x.day+(y.month-x.month)*30;
            }
        }
        else {
            return y.day-x.day+(y.month-x.month)*30+(y.year-x.year)*365;
        }
    }

}
class Room{
    private int roomNumber;
    private int beds;
    private double price;
    private boolean empty;

    public Room(int roomNumber, int beds, double price, boolean empty) {
        this.roomNumber = roomNumber;
        this.beds = beds;
        this.price = price;
        this.empty = empty;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getBeds() {
        return beds;
    }

    public void setBeds(int beds) {
        this.beds = beds;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isEmpty() {
        return empty;
    }

    public void setEmpty(boolean empty) {
        this.empty = empty;
    }
}
class Group {
    private String name; // name of group
    private int number; // number of rooms allocated to the group
    public Group(String name, int number) {
        this.name = name;
        this.number = number;
    }
    Room allRooms[]=new Room[100];
    public String getName() {return name;}
    public int getNumber() {return number;}
    int[] gRooms = new int[number];
    // array to hold room numbers allocated to the group
    public double bill(){
        double totalCost=0;
        double roomCost=0;
        for (int i=0;i<number;i++){
            for (int j=0;j<100;j++) {
                roomCost=allRooms[j].getPrice();
            }
            totalCost=totalCost + roomCost;
        }
        return totalCost;
    }


}
class GClient extends Client{
    private String groupName;

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
}
