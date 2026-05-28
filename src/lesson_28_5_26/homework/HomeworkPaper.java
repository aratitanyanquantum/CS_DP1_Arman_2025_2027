package lesson_28_5_26.homework;

import java.util.ArrayList;

public class HomeworkPaper {
    public static void main(String[] args) {

    }
}
class Trip {
    private int tripNumber; // id of the trip
    private String tripTitle; // trip Name
    private String tripDesc; // trip description
    private int placesFilled; // number of places filled
    private boolean isRunning; // status of the trip
    private ArrayList<String> tList = new ArrayList<String>();
    public Trip(int tripNumber, String tripTitle, String tripDesc) {
        this.tripNumber = tripNumber;
        this.tripTitle = tripTitle;
        this.tripDesc = tripDesc;
        this.placesFilled = 0;
        this.isRunning = false;
    }

    public String getTripTitle() {return tripTitle;}
    public ArrayList<String> getList() {return tList;}
    public int getPlacesFilled() {return placesFilled;}
    public boolean isRunning() {return isRunning;}
    public void setTripTitle(String tripTitle) {
        this.tripTitle = tripTitle;
    }
    public void updatePlacesFilled() {
        this.placesFilled++;
        if (this.placesFilled>9) {
            this.isRunning = true;
        }
    }
    public void addStudentToTripList(Student s){
        tList.add(s.getName());
    }
    // all accessor and mutator methods are present but not shown
}
class Student {
    private String sId; // unique id of the student
    private String sName; // name of the student
    private int sGrade; // grade level of the student
    private String tripAssigned; // trip Title assigned to the student
    public int[] sPreferenceList; // preferred trip numbers

    public Student(String sID, String sName, int sGrade, int[]sPreferenceList) {
        this.sId = sId;
        this.sName = sName;
        this.sGrade = sGrade;
        this.sPreferenceList = sPreferenceList;
        this.tripAssigned = "zzz";
    }

    public void setTripAssigned(String tripAssigned) {
        this.tripAssigned = tripAssigned;
    }
    public String getName() {return sName;}
    public String getTripAssigned() {return tripAssigned;}
    // all accessor and mutator methods are present but not shown
}
class TripAllocator {
    private int[][] popularity=new int[16][5];
    private Trip[] allTrips = new Trip[16];
    private Student[] allStudents = new Student[250];
    public void assignTrip(Student s){
        for (int i = 0; i < 10; i++) {
            if (allTrips[s.sPreferenceList[i]].getPlacesFilled()<25){
                allTrips[s.sPreferenceList[i]].addStudentToTripList(s);
                return;
            }
        }
    }
    public void displayPlacesLeft(){
        for (int i = 0; i < allTrips.length; i++){
            if (allTrips[i].isRunning()&&allTrips[i].getPlacesFilled()<25){
                System.out.print("Trip "+(i+1)+": "+allTrips[i].getTripTitle()+"            Placed left: "+(25-allTrips[i].getPlacesFilled()));
            }
            System.out.println();
        }
        System.out.println();
    }
    public int noTrip(){
        int count = 0;
        for (int i = 0; i < allStudents.length; i++){
            if (allStudents[i].getTripAssigned().equals("zzz")){
                count++;
            }
        }
        return count;
    }
    public static void avgPopularity(int[][]popularity, int[]tripPop){
        for (int i = 0; i < 16; i++){
            int sum=0;
            int avg=0;
            for (int j = 0; j < 5; j++){
                sum=sum+popularity[i][j];
                avg=sum/5;
            }
            tripPop[i]=avg;
        }
    }
    public void declinedTrips(){
        int[] tripPop=new int[16];
        avgPopularity(popularity, tripPop);
        for (int i=0;i<16;i++){
            if (popularity[i][0]<tripPop[i]) {
                System.out.println(allTrips[i].getTripTitle());
            }

        }
        System.out.println();
    }
    ArrayList <String> aList = new ArrayList <String>();
    public void aMethod()
    {
        for (int n=0; n<16; n++){
            if(allTrips[n].isRunning () == false){
                for (int i=0;i <allTrips[n].getList () .size(); i++){
                    aList.add((String) allTrips[n].getList().get (i));

                }
            }

        }


    }
}
