package lesson_3_4_26.homework;

import java.util.Arrays;

public class Cylinders {
    public static void main() {
        Cylinder c1=new Cylinder(45,23);
        Cylinder c2=new Cylinder(2,3);
        Cylinder c3=new Cylinder(1,0);
        Cylinder c4=new Cylinder(89);
        Cylinder c5=new Cylinder();
        System.out.println(Cylinder.count);
        Cylinder cylinders[]=new Cylinder[]{c1,c2,c3,c4,c5};

    }
}
class Cylinder {
    double radius;
    double height;
    static double pi=3.14;
    static int count=0;
    static void increaseCount(){
        count++;
    }
    Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
        increaseCount();
    }
    Cylinder(double radius) {
        this.radius = radius;
        height = 1.0;
        increaseCount();
    }

    Cylinder() {
        radius = 1.0;
        height = 1.0;
        increaseCount();
    }
    static double areaFull(Cylinder a) {
        return (2*pi*a.radius*a.radius)*2*pi*a.radius*a.height;
    }
    static double areaSide(Cylinder a) {
        return 2*pi*a.radius*a.height;
    }
    static double areaBase(Cylinder a) {
        return 2*pi*a.radius*a.radius;
    }
    static double volume(Cylinder a) {
        return (areaBase(a)/2)* a.height;
    }


    static boolean areEqual(Cylinder a, Cylinder b) {
        return a.radius == b.radius && a.height == b.height;
    }

    static Cylinder secondSmallestVolume(Cylinder a[]) {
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


}