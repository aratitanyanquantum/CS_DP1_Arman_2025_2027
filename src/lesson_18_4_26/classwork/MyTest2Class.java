package lesson_18_4_26.classwork;
import java.util.ArrayList;

public class MyTest2Class {
    public static void main() {
        Test1 test2 = new Test1();
        test2.b=190;
        test2.c=190;
        test2.d=190;

        ArrayList<Double> studentNames = new ArrayList<Double>();
        String a = "hello";
        String b = new String("hello");

        System.out.println(a == b);       // false
        System.out.println(a.equals(b));  // true


    }
}
