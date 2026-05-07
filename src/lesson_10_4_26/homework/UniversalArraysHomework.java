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
    private int [] arrayUniv;
    private int count;
    Random rand=new Random();

    UniversalArray(int size){
        count = size;
        arrayUniv = new int[size];
    }
    UniversalArray(int a, int b, int c, int d, int e){
        count=5;
        arrayUniv=new int[]{a,b,c,d,e};
    }
    void initArray(){
        if (count <= 0){
            count = 1;
            arrayUniv = new int[count];
        }
        for (int i = 0; i < arrayUniv.length; i++){
            arrayUniv[i] = rand.nextInt(1,21);
        }
    }
    void printArray(){
        System.out.println();
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            for (int i = 0; i < arrayUniv.length; i++){
                System.out.print(arrayUniv[i]+"  ");
            }
        }
    }
    void printMax(){
        System.out.println();
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            int max=arrayUniv[0];
            int maxIndex=0;
            for (int i = 1; i < arrayUniv.length; i++){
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
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            int min=arrayUniv[0];
            int minIndex=0;
            for (int i = 1; i < arrayUniv.length; i++){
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
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            boolean isPalindrome=true;
            for (int i=0, j=arrayUniv.length-1; i<arrayUniv.length; i++){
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
        for (int i = 0; i < arrayUniv.length- 1; i++) {
            for (int j = 0; j < arrayUniv.length- 1 - i; j++) {
                if (arrayUniv[j] > arrayUniv[j + 1]) {
                    int temp = arrayUniv[j];
                    arrayUniv[j] = arrayUniv[j + 1];
                    arrayUniv[j + 1] = temp;
                }
            }
        }
    }
    private void selectionSort(){
        for (int i = 0; i < arrayUniv.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arrayUniv.length; j++) {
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
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            boolean isPartOfArray=false;
            for (int i=0; i<arrayUniv.length; i++){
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
        if (arrayUniv.length<=0) System.out.println("Empty Array");
        else {
            int maxCount=1;
            int element=arrayUniv[0];
            for (int i=0; i< arrayUniv.length; i++){
                int countLocal=1;
                for (int j=0; j< arrayUniv.length; j++){
                    if (arrayUniv[i]==arrayUniv[j] && i!=j && arrayUniv[j]!=0){
                        countLocal++;
                    }
                }
                if  (countLocal>maxCount){
                    maxCount=countLocal;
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
        if (count<=0) {
            count=1;
            arrayUniv=new int[]{count};

        }
        else {
            if (count==arrayUniv.length) {
                int[] temp = new int[arrayUniv.length];
                for (int i = 0; i < arrayUniv.length; i++) {
                    temp[i] = arrayUniv[i];
                }
                arrayUniv=new int[arrayUniv.length*2];
                for (int i = 0; i < temp.length; i++) {
                    arrayUniv[i]=temp[i];
                }
                arrayUniv[temp.length]=a;
            }
            count++;
        }
    }
    void deleteLastElement(){
        System.out.println();
        if (arrayUniv.length<=0) System.out.print("Empty Array");
        else {
            count--;
            int[] temp = new int[count];
            for (int i = 0; i < temp.length; i++) {
                temp[i] = arrayUniv[i];
            }
            arrayUniv=new int[count];
            for (int i = 0; i < count; i++) {
                arrayUniv[i] = temp[i];
            }

        }
    }



}
