package lesson_3_4_26.homework;

import java.util.Arrays;

public class PointAndVector {
    public static void main() {
        Point point1=new Point(4,3);
        Point point2=new Point(2,2);
        Point point3=point1.bigPoint();
        Point point4=new Point(6,6);
        Point point5=new Point(-12,7);

        Point point6=new Point(19,19);

        point3.printPoint();

        Point points[]=new Point[]{point1,point2, point3, point4, point5, point6};
        (point1.minDistance(points)).printPoint();
        System.out.println(point1.sameLinePoints(points));


        Vector vector1=new Vector(point1,point2);
        vector1.printVector();
    }
}
class Point{
    int x;
    int y;
    Point(int x,int y){
        this.x=x;
        this.y=y;
    }
    Point(Point a){
        x=a.x;
        y=a.y;
    }
    void printPoint(){
        System.out.println("x:"+x+" y:"+y);
    }
    void printEqual(Point a){
        if (x==a.x && y==a.y){
            this.printPoint();
        }
    }
    int quarterPrint(){
        if (x==0 || y==0) {
            return 0;
        }
        else {
            if (x>0) {
                if (y>0) return 1;
                else return 4;
            }
            else if (y>0) return 3;
            else return 2;
        }
    }
    double distancePoint(Point a){
            return Math.sqrt(Math.pow(x-a.x, 2)+Math.pow(y-a.y, 2));
        }
    Point bigPoint() {
        return new Point(this.x * 4, this.y * 4);
    }
    Point minDistance(Point a[]) {
        double temp[] = new double[a.length];
        int index=-1;
        Point origin = new Point(0, 0);
        for (int i = 0; i < a.length; i++) {
            temp[i] = a[i].distancePoint(origin);
        }
        Arrays.sort(temp);
        for (int i = 0; i < a.length; i++) {
            if (a[i].distancePoint(origin)==temp[0]) {
                index=i;
            }
        }
        return a[index];
    }
    boolean sameLine(Point a, Point b){
        return triangleArea(a,b)==0;
    }
    boolean isTraingle (Point c, Point b) {
        double ab = this.distancePoint(b);
        double ac = this.distancePoint(c);
        double bc = b.distancePoint(c);

        return ((ab + ac > bc) && (ab + bc > ac) && (ac + bc > ab));

    }
    double triangleArea(Point b, Point c) {
        double ab = this.distancePoint(b);
        double ac = this.distancePoint(c);
        double bc = b.distancePoint(c);

        double s = (ab + ac + bc) / 2.0;

        return Math.sqrt(s * (s - ab) * (s - ac) * (s - bc));
    }
    Point midPoint(Point a){
        return  new Point((this.x+a.x)/2,(this.y+a.y)/2);
    }
    boolean isInsideCircle(Point center, double radius){
        double distanceToCenter=distancePoint(center);
        return (distanceToCenter<=radius);
    }
    int sameLinePoints(Point points[]){
           int maxCount=2;
        for (int i = 0; i < points.length - 1; i++) {
            for (int j = i + 1; j < points.length; j++) {
                int count = 2;
                for (int k = 0; k < points.length; k++) {
                    if (k != i && k != j && points[i].sameLine(points[j], points[k])) {
                        count++;
                    }
                }
                if (count > maxCount) {
                    maxCount = count;
                }
            }
        }

        return maxCount;
    }
}
class Vector{
    Point start;
    Point end;

    Vector(Point start, Point end){
        this.start=start;
        this.end=end;
    }

    void printVector(){
        System.out.print("Start Point: ");
        start.printPoint();
        System.out.print("End Point: ");
        end.printPoint();
    }

    double length(){
        return start.distancePoint(end);
    }
    boolean isParallel(Vector other) {
        double vx1 = this.end.x - this.start.x;
        double vy1 = this.end.y - this.start.y;

        double vx2 = other.end.x - other.start.x;
        double vy2 = other.end.y - other.start.y;

        return (vx1 * vy2 - vy1 * vx2) == 0;
    }
    double angleBetween(Vector other) {
        double vx1 = this.end.x - this.start.x;
        double vy1 = this.end.y - this.start.y;

        double vx2 = other.end.x - other.start.x;
        double vy2 = other.end.y - other.start.y;

        double dot = vx1 * vx2 + vy1 * vy2;

        double len1 = this.length();
        double len2 = other.length();

        if (len1 == 0 || len2 == 0) return 0;

        double cosTheta = dot / (len1 * len2);

        cosTheta = Math.max(-1.0, Math.min(1.0, cosTheta));

        return Math.acos(cosTheta);
    }
    double scalarProduct(Vector other){
        return this.length() * other.length()*Math.cos(this.angleBetween(other));
    }
    Vector add(Vector other) {
        double vx1 = this.end.x - this.start.x;
        double vy1 = this.end.y - this.start.y;

        double vx2 = other.end.x - other.start.x;
        double vy2 = other.end.y - other.start.y;

        Point newStart = new Point(0, 0);
        Point newEnd = new Point((int)(vx1 + vx2), (int)(vy1 + vy2));

        return new Vector(newStart, newEnd);
    }
    Vector maxLength(Vector others[]){
        int index=-1;
        double temp[]=new double[others.length];
        for (int i = 0; i < others.length; i++) {
            temp[i]=this.length();
        }
        Arrays.sort(temp);
        for (int i = 0; i < others.length; i++) {
            if (others[i].length()==temp[0]) {
                index=i;
                break;
            }
        }
        return others[index];
    }



}
