package lesson_16_5_26.Homework1;
import java.util.LinkedList;


public class RestaurantClassDemo {

    public static void main(String[] args) {
        Payment[] tables = new Payment[50];
        tables[1] = new Payment();
        tables[2] = new Payment();
        FoodItem a = new FoodItem("f102", 2);
        FoodItem b = new FoodItem("f100", 1);
        DrinkItem c = new DrinkItem("d102", 3);
        tables[1].addFoodItem(a);
        tables[1].addFoodItem(b);
        tables[2].addDrinkItem(c);
        tables[2].addDrinkItem(new DrinkItem("d103",1));
        System.out.println(tables[1].getFiCount());
        System.out.println(Payment.getFoodTax());
        System.out.println(tables[2].getDi(1).getItemCode());
        //Exercise 16b
        System.out.println(tables[40].getDiCount());
        System.out.println(tables[2].getFi(2).getItemCode());


        Item[] pl = new Item[200];

        double finalBill = tables[10].calculateBill(pl);

        //18b
        LinkedList<Item> priceLL = new LinkedList<Item>();

    }
}
class Payment {
    private FoodItem[] fi = new FoodItem[100];
    private int fiCount;
    private static double foodTax = 0.2; // 20% sales tax added to
                                        // all food prices
    private DrinkItem[] di = new DrinkItem[100];
    private int diCount;
    private static double drinkTax = 0.1; // 10% sales tax added to
                                            //all drink prices
    public Payment() {
        fiCount = 0;
        diCount = 0;
    }
    public DrinkItem getDi(int x) {
        return di[x];
    }
    public FoodItem getFi(int x) {
        return fi[x];
    }
    // all other accessor and mutator methods are included
    public void addFoodItem(FoodItem foodItem) {
        fi[fiCount] = foodItem;
        fiCount++;
    }
    public void addDrinkItem(DrinkItem drinkItem) {
       di[diCount] = drinkItem;
       diCount++;
    }
    public static double getFoodTax() {
        return foodTax;
    }
    public static double getDrinkTax() {
        return  drinkTax;
    }
    public int getFiCount() {
        return fiCount;
    }
    public int getDiCount(){
        return diCount;
    }
    public static void changePrice(double newPrice, LinkedList<Item> priceLL, String c) {
        boolean codeFound=false;
        int w=-1;
        while (!codeFound || w>200){
            w++;
            if (priceLL.get(w).getCode().equals(c)){
                codeFound=true;
                break;
            }
        }
        if (!codeFound){
            System.out.println("No item with such code - Error");
            return;
        }
        else {
            priceLL.get(w).setPrice(newPrice);
        }
    }


    public static double findPrice(Item[] pl, String c){
        for(int i = 0; i < pl.length; i++){
            if (pl[i].getCode().equals(c)){
                return pl[i].getPrice(); //assuming the item exists in the array.
            }
        }
        return 0;
    }

    public double calculateBill(Item[] pl){
        double finalBill=0;
        for(int i = 0; i < fiCount; i++){
            finalBill=finalBill+findPrice(pl,fi[i].getItemCode())*(1+getFoodTax());
        }
        for(int i = 0; i < diCount; i++){
            finalBill=finalBill+findPrice(pl,di[i].getItemCode())*(1+getDrinkTax());
        }
        return finalBill;
    }


}
class FoodItem {
    private String itemCode;
    private int quantity;

    public FoodItem(String x, int y) {
        itemCode = x;
        quantity = y;
    }
    public String getItemCode(){
        return itemCode;
    }
    // all other accessor and mutator methods are included
}
class DrinkItem{
    private String itemCode;
    private int quantity;

    public DrinkItem(String x, int y) {
        itemCode = x;
        quantity = y;
    }

    public String getItemCode(){
        return itemCode;
    }
    // all other accessor and mutator methods are included
}
class Item {
    private String code; // item code
    private String name; // item name
    private double price; // unit price before tax
    public String  getCode(){
        return code;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    // all accessor, mutator and constructor methods are included
}