package lesson_3_4_26.homework;

public class EmployeeAndCompany {
    public static void main() {
        Employee employee1=new Employee(100, "Joseph", "Stalin", 71,true, 25, 29990, false, "Government");
        Employee employee2 = new Employee(101, "John", "Doe", 30, true, 5, 55000, true, "IT");
        Employee employee3 = new Employee(102, "Jane", "Smith", 28, false, 4, 52000, true, "HR");
        Employee employee4 = new Employee(103, "Michael", "Johnson", 45, true, 20, 80000, true, "Finance");
        Employee employee5 = new Employee(104, "Emily", "Davis", 35, false, 10, 62000, true, "Marketing");
        Employee employee6 = new Employee(105, "David", "Brown", 50, true, 25, 90000, false, "Management");
        Employee employee7 = new Employee(106, "Sarah", "Wilson", 26, false, 2, 48000, true, "Support");
        Employee employee8 = new Employee(107, "Chris", "Taylor", 40, true, 15, 75000, true, "Engineering");
        Employee employee9 = new Employee(108, "Anna", "Anderson", 32, false, 7, 60000, true, "Design");
        Employee employees[]=new Employee[]{employee1, employee2, employee3, employee4, employee5, employee6, employee7, employee8};

        Company adidas=new Company();
        adidas.setWorkforce(employees);
        adidas.addEmployee(employee9);
        adidas.removeEmployee(105);
        adidas.listEmployees();
        adidas.highestPaidEmployee();
        adidas.printPromotionEligibleEmployees();
    }

}

class Employee {
    int ID;
    String firstName;
    String lastName;
    int age;
    boolean gender; //true is male
    int yearsOfExperience;
    double baseSalary;
    boolean isFullTime;
    String department;

    void baseSalaryValidation (double a) {
        if (this.baseSalary<0) {
            this.baseSalary=0;
            System.out.println("Invalid baseSalary");
        }
        else this.baseSalary=a;

    }
    void ageValidation (int a) {
        if (this.age<16 && this.age!=0) {
            this.age=16;
            System.out.println("Illegal Worker, call ICE   !!!!!!");
        }
        else this.age=a;

    }
    void yOEValidation (int a) {
        if (this.yearsOfExperience<0) {
            this.yearsOfExperience=0;
            System.out.println("Invalid yearsOfExperience");
        }
        else this.yearsOfExperience=a;

    }
    void IDValidation(int a) {
        if (this.ID<0) {
            this.ID=0;
            System.out.println("Invalid ID");
        }
        else this.ID=a;
    }


    Employee (int a, String b, String c, int x, boolean d, int e, double f, boolean g, String h  ){
        IDValidation(a);
        firstName=b;
        lastName=c;
        ageValidation(x);
        gender=d;
        yOEValidation(e);
        baseSalaryValidation(f);
        isFullTime=g;
        department=h;
    }

    void printBriefInfo(){
        System.out.println("ID: "+ ID);
        System.out.println("Full Name: "+ firstName+" "+lastName);


    }

    void printFullInfo(){
        System.out.println("ID: "+ ID);
        System.out.println("Full Name: "+ firstName+" "+lastName);
        System.out.println("Age: "+age);
        System.out.println("Years of experience "+yearsOfExperience);
        System.out.println("Gender" );
        if (gender) System.out.print("Male");
        else System.out.print("Female");
        System.out.println("Base Salary "+ baseSalary);
        System.out.println("Is full time: "+isFullTime);
        System.out.println("Department: "+department);

    }
    double calculateSalary(){
        double salary=0;
        if (yearsOfExperience>=10) {
            salary=1.5*baseSalary;
        }
        else {
            salary=baseSalary+1.25*baseSalary;
        }
        if (!isFullTime) salary=salary/2;
        return salary;
    }
    double calculateSalary(double rate){
        return rate*calculateSalary();
    }
    boolean isEligibleForPromotion(){
        return   (yearsOfExperience>=5);
    }
}
class Company {
    String name;
    int yearFounded;
    String industry;
    Employee[] workforce;
    int count;

    void setWorkforce(Employee a[]) {
        workforce=a;
        count=a.length;
    }
    void addEmployee(Employee a){
        Employee[] newArr = new Employee[workforce.length + 1];

        System.arraycopy(workforce, 0, newArr, 0, workforce.length);

        newArr[workforce.length] = a;

        workforce = newArr;
        count = workforce.length;
    }
    void removeEmployee(int id) {
        int index = -1;

        for (int i = 0; i < workforce.length; i++) {
            if (workforce[i].ID == id) {
                index = i;
                break;
            }
        }

        if (index == -1) return;

        Employee[] newArr = new Employee[workforce.length - 1];

        System.arraycopy(workforce, 0, newArr, 0, index);
        System.arraycopy(workforce, index + 1, newArr, index, workforce.length - index - 1);

        workforce = newArr;
        count = workforce.length;
    }
    void listEmployees(){
        for (int i = 0; i < workforce.length; i++) {
            workforce[i].printBriefInfo();
        }
    }
    void highestPaidEmployee(){
        double maxSalary=workforce[0].calculateSalary();
        int index=0;
        for (int i = 0; i < workforce.length; i++) {
            if (workforce[i].calculateSalary()>maxSalary) {
                maxSalary=workforce[i].calculateSalary();
                index=i;
            }
        }
        System.out.println("Employee with the highest salary:");
        workforce[index].printBriefInfo();
    }
    void printPromotionEligibleEmployees(){
        System.out.println("Employees eligible for promotion:");
        for (int i = 0; i < workforce.length; i++) {
            if (workforce[i].isEligibleForPromotion()) {
                workforce[i].printBriefInfo();
            }
        }
    }

}
