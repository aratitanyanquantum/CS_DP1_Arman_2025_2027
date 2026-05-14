package lesson_17_4_26.homework;

public class EmployeesAndSportmans {
    public static void main() {
        Employee e1 = new Employee(
                "Julius", "Caesar", 55, 80, 20000,
                "Rome", 30, true, "caesar@gmail.com", "Roman Senate"
        );
        Employee e2 = new Employee(
                "Cleopatra", "VII", 39, 60, 25000,
                "Egypt", 20, false, "cleo@gmail.com", "Alexandria Palace"
        );
        Employee e3 = new Employee(
                "Napoleon", "Bonaparte", 45, 70, 30000,
                "France", 25, true, "napoleon@gmail.com", "Paris HQ"
        );
        Sportsman s1 = new Sportsman(
                "Sparta Team", 5,
                "Leonidas", "I", 40, 85, 15000,
                "Greece", 15, true,
                "leo@gmail.com", "Sparta"
        );
        Sportsman s2 = new Sportsman(
                "Mongol Riders", 12,
                "Genghis", "Khan", 65, 90, 40000,
                "Mongolia", 40, true,
                "khan@gmail.com", "Steppe HQ"
        );
        e1.printFullInfo();
        e2.printFullInfo();
        e3.printFullInfo();
        s1.printFullInfo();
        s2.printFullInfo();
    }
}
class Employee {
    protected String name;
    protected String surname;
    protected int age;
    protected int weight;
    protected int salary;
    protected String country;
    protected int yOX; //years of experience
    protected boolean gender; //true is male
    protected String gmail;
    protected String address;

    Employee(String name, String surname, int age, int weight, int salary, String country, int yOX, boolean gender, String gmail, String address) {
        this.name = name;
        this.surname = surname;
        this.age = ageValidation(age);
        this.weight = weightValidation(weight);
        this.salary = salaryValidation(salary);
        this.country = country;
        this.yOX = yOXValidation(yOX);
        this.gender = gender;
        this.gmail = gmailValidation(gmail);
        this.address = address;
    }

    Employee(){
    }

    private int ageValidation(int a){
        if (a<0 || a>150) return 0;
        else return a;
    }
    private int yOXValidation(int a){
        if (a<0) return 0;
        else return a;
    }
    private int weightValidation(int a){
        if (a<0) return 0;
        else return a;
    }
    private int salaryValidation(int a){
        if (a<10000) return 10000;
        else return a;
    }
    private String gmailValidation(String a){
        boolean valid=true;
        if (a==null) valid=false;
        else if (!a.endsWith("@gmail.com") || !(a.length()>"@gmail.com".length())) valid=false;
        if (valid) return a;
        else return null;
    }

    void setSalary(int salary){
        this.salary = salaryValidation(salary);
    }
    void setyOX(int yOX){
        this.yOX = yOXValidation(yOX);
    }
    void setAge(int age){
        this.age = ageValidation(age);
    }

    void printFullInfo(){
        System.out.println();
        System.out.println("Name: " + this.name);
        System.out.println("Surname: " + this.surname);
        System.out.println("Age: " + this.age);
        System.out.println("Weight: " + this.weight);
        System.out.println("Salary: " + this.salary);
        System.out.println("Country: " + this.country);
        System.out.println("YOX: " + this.yOX);
        System.out.println("Gender: " + this.gender);
        System.out.println("Gmail: " + this.gmail);
        System.out.println("Address: " + this.address);

    }
    void printPartialInfo(){
        System.out.println();
        System.out.println("Name: " + this.name);
        System.out.println("Surname: " + this.surname);
        System.out.println("Country: " + this.country);

    }

}
class Sportsman extends Employee {
    private String team;
    private int trophies;

    private int trophiesValidation(int a){
        if (a<0) return 0;
        else return a;
    }
    void setTeam(String team){
        this.team = team;
    }
    void setTrophies(int trophies){
        this.trophies = trophiesValidation(trophies);
    }

    Sportsman (String team, int trophies, String name, String surname, int age, int weight, int salary, String country, int yOX, boolean gender, String gmail, String address) {
        super(name,surname,age,weight,salary,country,yOX,gender,gmail,address);
        this.trophies=trophiesValidation(trophies);
        this.team = team;
    }
    @Override
    void printFullInfo(){
        super.printFullInfo();
        System.out.println("Team: " + this.team);
        System.out.println("Trophies: " + this.trophies);
        System.out.println();
    }

}
