package lesson_10_4_26.homework;
import java.util.Random;
public class UniversalArraysHomework {
    public static void main() {
        UniversalArray univArray1=new UniversalArray(8);
        univArray1.initArray();
        univArray1.printArray();
        univArray1.printMax();
        univArray1.printMin();
        UniversalArray univArray2=new UniversalArray(1,19,256,19,1);
        univArray2.isPalindrome();
        UniversalArray univArray3=new UniversalArray(89,19,789,19,89);
        univArray3.maximumCount();


        UniversalArray univArray4=new UniversalArray(29);
        univArray4.initArray();
        univArray4.printArray();
        univArray4.deleteLastElement();
        univArray4.printArray();
        univArray4.addElement(1902);
        univArray4.printArray();



    }
}
class UniversalArray{
    private int size;
    private int [] arrayUniv;

    Random rand=new Random();

    UniversalArray(int size){
        this.size = size;
        arrayUniv = new int[size];
    }
    UniversalArray(int a, int b, int c, int d, int e){
        size=5;
        arrayUniv=new int[]{a,b,c,d,e};
    }
    void initArray(){
        if (size == 0){
            size = 1;
            arrayUniv = new int[size];
        }
        for (int i = 0; i < size; i++){
            arrayUniv[i] = rand.nextInt(1,21);
        }
    }
    void printArray(){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            for (int i = 0; i < size; i++){
                System.out.print(arrayUniv[i]+"  ");
            }
        }
    }
    void printMax(){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            int max=arrayUniv[0];
            int maxIndex=0;
            for (int i = 1; i < size; i++){
                if (arrayUniv[i]>max){
                    max=arrayUniv[i];
                    maxIndex=i;
                }
            }
            System.out.print("Max number is "+max+" at index "+maxIndex);
        }
    }
    void printMin(){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            int min=arrayUniv[0];
            int minIndex=0;
            for (int i = 1; i < size; i++){
                if (arrayUniv[i]<min){
                    min=arrayUniv[i];
                    minIndex=i;
                }
            }
            System.out.print("Min number is "+min+" at index "+minIndex);
        }
    }
    void isPalindrome(){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            boolean isPalindrome=true;
            for (int i=0, j=size-1; i<size; i++){
                if (arrayUniv[i]!=arrayUniv[j]){
                    isPalindrome=false;
                    break;
                }
                j--;
            }
            System.out.print("Is palindrome: "+isPalindrome);
        }
    }
    private void bubbleSort(){
        for (int i = 0; i < size- 1; i++) {
            for (int j = 0; j < size- 1 - i; j++) {
                if (arrayUniv[j] > arrayUniv[j + 1]) {
                    int temp = arrayUniv[j];
                    arrayUniv[j] = arrayUniv[j + 1];
                    arrayUniv[j + 1] = temp;
                }
            }
        }
    }
    private void selectionSort(){
        for (int i = 0; i < size - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < size; j++) {
                if (arrayUniv[j] < arrayUniv[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arrayUniv[i];
            arrayUniv[i] = arrayUniv[minIndex];
            arrayUniv[minIndex] = temp;
        }
    }
    void isPartOfArray(int target){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            boolean isPartOfArray=false;
            for (int i=0; i<size; i++){
                if (arrayUniv[i]==target) {
                    isPartOfArray=true;
                    break;
                }
            }
            System.out.print(target+" is Part of Array: "+isPartOfArray);
        }
    }
    void maximumCount(){
        System.out.println();
        if (size<=0) System.out.println("Empty Array");
        else {
            int maxCount=1;
            int element=arrayUniv[0];
            for (int i=0; i<size; i++){
                int count=1;
                for (int j=0; j<size; j++){
                    if (arrayUniv[i]==arrayUniv[j] && i!=j){
                        count++;
                    }
                }
                if  (count>maxCount){
                    maxCount=count;
                    element=arrayUniv[i];
                }
            }
            if (maxCount>=2) {
                System.out.println("Most frequent element: "+element);
                System.out.println("Frequency: "+maxCount);
            }

        }

    }
    void addElement(int a){
        System.out.println();
        if (size<=0) {
            size++;
            arrayUniv=new int[]{a};

        }
        else {
            int[] temp = new int[size];
            for (int i = 0; i < size; i++) {
                temp[i] = arrayUniv[i];
            }
            size++;
            arrayUniv=new int[size];
            for (int i = 0; i < size-1; i++) {
                arrayUniv[i]=temp[i];
            }
            arrayUniv[size-1]=a;
        }
    }
    void deleteLastElement(){
        System.out.println();
        if (size<=0) System.out.print("Empty Array");
        else {
            size--;
            int[] temp = new int[size];
            for (int i = 0; i < size; i++) {
                temp[i] = arrayUniv[i];
            }
            arrayUniv=new int[size];
            for (int i = 0; i < size; i++) {
                arrayUniv[i] = temp[i];
            }

        }
    }



}
