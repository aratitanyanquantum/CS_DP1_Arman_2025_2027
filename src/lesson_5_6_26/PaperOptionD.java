package lesson_5_6_26;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.Collections;

public class PaperOptionD {
    public static void main(String[] args) {
        try{
            Scanner read = new Scanner(new File("C:\\Users\\User\\Desktop\\Brands.txt"));
            Brand b1 = new Brand(read.next(), read.nextFloat());
        } catch (FileNotFoundException e){
            System.out.println(e);
        }

    }
}
class Product {
    private String prodCode; // eg X123
    private String prodType; // eg Sunscreen
    private String prodDescription; // about the product
    private Brand prodBrand; // an object of type Brand
    private int prodSale; // number of units sold

    public Product(String prodCode, String prodType, String prodDescription, Brand prodBrand, int prodSale) {
        this.prodCode = prodCode;
        this.prodType = prodType;
        this.prodDescription = prodDescription;
        this.prodBrand = prodBrand;
        this.prodSale = prodSale;
    }
    public Product() {}

    public int getProdSale(){
        return prodSale;
    }
    public Brand getProdBrand(){
        return prodBrand;
    }
    public String getProdDescription(){
        return prodDescription;
    }

    public void printBriefInto(){
        System.out.println("Type: "+prodType+" , sale: "+prodSale);
        System.out.println();
    }
    // all accessor and mutator methods are present but not shown
}
class Brand {
    private String brandName;
    private float brandPrice; // price of the product of this brand
    public Brand(String brandName, float brandPrice) {
        this.brandName = brandName;
        this.brandPrice = brandPrice;
    }
    public float getBrandPrice() {
        return brandPrice;
    }
    // all accessor and mutator methods are present but not shown
}
class ProductManagement {
    private Product[] allProducts = new Product[25];
    public void sortProducts(){
        int n=allProducts.length;
        for (int i=0;i<n-1;i++){
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (allProducts[j].getProdSale() < allProducts[minIdx].getProdSale()) {
                    minIdx = j;
                }
            }

            Product temp = allProducts[minIdx];
            allProducts[minIdx] = allProducts[i];
            allProducts[i] = temp;
        }
        int w=0;
        int k=n-1;
        while (w>=k){
            Product temp = allProducts[w];
            allProducts[w] = allProducts[k];
            allProducts[k] = temp;
            w++;
            k--;
        }

    }
    public void printProducts(){
        for(int i=0;i<25;i++){
            allProducts[i].printBriefInto();
        }
    }
}
class Invoice {
    private String invoiceID; // identifies a unique invoice
    private static Product[] products = new Product[20]; // list of products purchased
    private static int[] prodQuantity = new int[20]; // number of items of a particular product purchased
    private boolean qualifiesForDiscount; // default value is false
    private int numOfProducts; // how many products in this invoice
    // constructor is defined, code not shown
    public String getInvoiceID(){
        return invoiceID;
    }
    // all accessor and mutator methods are present but not shown
    public void addProduct(Product product, int quantity) {
        try{
            products[numOfProducts]=product;
            prodQuantity[numOfProducts]=quantity;
            numOfProducts++;
            setQualifiesForDiscount();

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Max amount of items already ordered");
        }

    }
    public void setQualifiesForDiscount(){
        float totalPrice=0;
        for (int i=0;i<numOfProducts;i++){
            totalPrice+=(prodQuantity[i]*products[i].getProdBrand().getBrandPrice());
        }
        if (totalPrice>3000) qualifiesForDiscount = true;
    }
}
class Supplier {
    private String supplierName;
    private String supplierCountry;
    private String[] productNames = new String[10];
    public Supplier(String supplierName, String supplierCountry, String[] productNames) {
        this.supplierName = supplierName;
        this.supplierCountry = supplierCountry;
        this.productNames = productNames;
    }
    public String getSupplierName(){
        return supplierName;
    }
    public String getSupplierCountry(){
        return supplierCountry;
    }
    public int getProductNamesLength(){
        return  productNames.length;
    }
    public String getProductName(int index){
        return productNames[index];
    }
    // all accessor and mutator methods are present but not shown
    public String displayData() {
        return ("Supplier: " + supplierName + ", Country: " + supplierCountry);
    }
}
class SupplierManager {
    LinkedList<Supplier> supplierList;
    public SupplierManager() {
        supplierList = new LinkedList<>();
    }
    public void addSupplier(Supplier newSupplier) {
        supplierList.add(newSupplier);
        supplierList.sort(Comparator.comparing(Supplier::getSupplierName));

    }
    public void displayList() {
        for (int i=0;i<supplierList.size();i++){
            System.out.println(supplierList.get(i).displayData());
        }
        System.out.println();
    }
    public static int countOfSuppliers(LinkedList<Supplier> supplierList, String country, int n) {
        int countrySuppliers=0;
        if (n<0) return countrySuppliers;
        else {
            if (supplierList.get(n-1).getSupplierName().equals(country)) {
                countrySuppliers++;
            }
            return countOfSuppliers(supplierList, country, n-1);
        }
    }
}