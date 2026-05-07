package lesson_18_4_26.classwork2;
import lesson_18_4_26.classwork.MyTest1Class;
import lesson_18_4_26.classwork.Test1;


class Test2 extends Test1 {
    Test2(){
        super();

        System.out.println(this.b);
        System.out.println(this.d);
    }

}

public class MyTest3Class {
    public static void main() {
        Test2 test2 = new Test2();
        System.out.println(test2.d);
    }
}

