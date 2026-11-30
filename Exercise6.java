//CREATE A PRODUCT CLASS WITH 3 CONSTRUCTORS:NO ARGUMENT, ONE PARAMETER FOR NAME, AND TWO PARAMETERS FOR NAME AND PRICE. DISPLAY OBJECTS CREATED USING EACH CONSTRUCTOR. 

public class Exercise6 {
    public static void main(String[] args) {
        product obj1 = new product();
        obj1.display();

        product obj2 = new product("Laptop");
        obj2.display();

        product obj3 = new product("Smartphone", 699.99);
        obj3.display();
    }
}

class product {
    String name;
    double price;

    product() {
        this.name = "Default Product";
    }

    product(String name) {
        this.name = name;
    }

    product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void display() {
        System.out.println("Product Name: " + name + "\nProduct Price: " + price);
    }
}
