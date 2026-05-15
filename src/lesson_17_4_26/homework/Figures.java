package lesson_17_4_26.homework;

import javax.sound.midi.Track;

public class Figures {
    public static void main() {
        Triangle f1=new Triangle(22,89);
        Triangle f2=new Triangle(14,100);
        Triangle f3=new Triangle(10,120);
        Rectangle f4=new Rectangle(15,90);
        Rectangle f5=new Rectangle(20,81);

        double []Areas=new double[]{f1.area(),f2.area(),f3.area(),f4.area(),f5.area()};
        for (int i=0;i<Areas.length;i++) {
            System.out.println("Figure "+(i+1)+" Area - "+Areas[i]);
            System.out.println();
        }
    }
}
class Figure {
    protected double dim1;
    protected double dim2;

    Figure(double dim1, double dim2) {
        this.dim1 = Math.abs(dim1);
        this.dim2 = Math.abs(dim2);
    }
    Figure() {
    }
    double getDim1(){
        return dim1;
    }
    double getDim2(){
        return dim2;
    }


    double area(){
        return dim1*dim1+dim2*dim2;
    }

}
class Rectangle extends Figure {
    @Override
    double area() {
        return dim1 * dim2;
    }

    Rectangle(double width, double height) {
        super(width, height);
    }
    Rectangle maxArea(Rectangle a[]){
        int index=0;
        double max=a[0].area();
        for(int i=0;i<a.length;i++){
            if(a[i].area()>max){
                max=a[i].area();
                index=i;
            }
        }
        return a[index];
    }
}
class Triangle extends Figure {
    @Override
    double area() {
        return dim1 * dim2*0.5;
    }
    Triangle(double width, double height) {
        super(width, height);
    }
}
