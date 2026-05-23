package lesson_10_4_26.classwork;

public class Figures {
    public static void main() {

    }
}
class Figure {
    private double dim1;
    private double dim2;

    Figure(double dim1, double dim2) {
        this.dim1=dim1;
        this.dim2=dim2;
    }

    double area(){
        return dim1*dim2*0.5;
    }
    double getDim1(){
        return dim1;
    }
    double getDim2(){
        return dim2;
    }
    int x=12;

}
class Figure2 extends Figure {
    Figure2(double dim1, double dim2) {
        super(dim1, dim2);
    }
    int x=64;
    void print(){
        System.out.println(super.x);
    }
}