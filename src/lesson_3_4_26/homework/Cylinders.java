package lesson_3_4_26.homework;

import java.util.Arrays;

public class  Cylinders {
    public static void main() {
        Cylinder c1=new Cylinder(45,23);
        Cylinder c2=new Cylinder(2,3);
        Cylinder c3=new Cylinder(1,0);
        Cylinder c4=new Cylinder(89);
        Cylinder c5=new Cylinder();
        Cylinder cylinders[]=new Cylinder[]{c1,c2,c3,c4,c5};
        System.out.println(Cylinder.getCount());
        System.out.println();
        Test t=new Test(99);
        t.modify(t);
        System.out.println(t.a);

    }
}
class Cylinder {
    private double radius;
    private double height;
    private static double pi=3.14;
    private static int count=0;

    private static void increaseCount(){
        count++;
    }
    private static double checkValues(double a){
        return Math.abs(a);
    }

    public Cylinder(double radius, double height) {
        this.radius = checkValues(radius);
        this.height = checkValues(height);
        increaseCount();
    }
    Cylinder(double radius) {
        this.radius = checkValues(radius);
        height = 1.0;
        increaseCount();
    }

    Cylinder() {
        radius = 1.0;
        height = 1.0;
        increaseCount();
    }
    public static double areaFull(Cylinder a) {
        return (2*pi*a.radius*a.radius)*2*pi*a.radius*a.height;
    }
    private static double areaSide(Cylinder a) {
        return 2*pi*a.radius*a.height;
    }
    private static double areaBase(Cylinder a) {
        return 2*pi*a.radius*a.radius;
    }
    public static double volume(Cylinder a) {
        return (areaBase(a)/2)* a.height;
    }


    static boolean areEqual(Cylinder a, Cylinder b) {
        return a.radius == b.radius && a.height == b.height;
    }

    private static Cylinder secondSmallestVolume(Cylinder a[]) {
        double areas[]=new double[a.length];
        for (int i = 0; i < a.length; i++) {
            areas[i]=areaFull(a[i]);
        }
        int index=-1;
        Arrays.sort(areas);
        for (int i = 0; i < a.length; i++) {
            if (areas[1]==areaFull(a[i])) {
                index=i;
                break;
            }
        }
        return a[index];
    }

    public static int getCount() {
        return count;
    }
    public double getRadius() {
        return this.radius;
    }
    public double getHeight() {
        return this.radius;
    }
    public void setRadius(double radius) {
        if (radius < 0) {
            this.radius = checkValues(radius);
        }
    }
    public void setHeight(double height) {
        if (height < 0) {
            this.height = checkValues(height);
        }
    }
    public void getFullInfo(){
        System.out.println("Radius: "+radius);
        System.out.println("Height: "+height);
        System.out.println("Volume: "+volume(this));
        System.out.println("Full Area: "+areaFull(this));
    }



}
class Test{
    int a;
    Test(int a) {
        this.a = a;
    }
    void modify(Test obj){
        obj=new Test(99);
    }
}
