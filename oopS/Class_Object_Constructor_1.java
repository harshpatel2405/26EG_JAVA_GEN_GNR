class PizzaSystem {
    String pizzaName;
    float size;
    int quantity;
    boolean extraCheese, extraToppings;
    double price;

    static int totalOrders = 0, totalPizzasSold = 0;
    static double totalRevenue = 0, discount, TAX;

    PizzaSystem(String pizzaName, float size, double price) {
        this.pizzaName = pizzaName;
        this.size = size;
        this.price = price;
        quantity = 5;
        extraCheese = false;
        extraToppings = false;
        totalOrders++;
        totalPizzasSold += quantity;
        totalRevenue = totalRevenue + (quantity * price);
    }

    PizzaSystem(String pizzaName, float size, double price, int quantity, boolean extraCheese, boolean extraToppings) {
        this.pizzaName = pizzaName;
        this.size = size;
        this.price = price;
        this.quantity = quantity;
        this.extraCheese = extraCheese;
        this.extraToppings = extraToppings;
        totalOrders++;
        totalPizzasSold += quantity;
        totalRevenue = totalRevenue + (quantity * price);
    }

    void displayPizza() {
        System.out.println("Pizza Name : " + pizzaName);
        System.out.println("Size : " + size);
        System.out.println("Price : " + price);
        System.out.println("Quantity : " + quantity);
        System.out.println("extraCheese : " + extraCheese);
        System.out.println("Extra Toppings : " + extraToppings);
        System.out.println("Total Orders : " + totalOrders);
        System.out.println("Total Pizza Sold : " + totalPizzasSold);
        System.out.println("Total Reveue : " + totalRevenue);
    }

    void comparePrice(PizzaSystem p) {
        if (price == p.price) {
            System.out.println("Both have same price");
        } else {
            System.out.println("Both does not have same price");
        }
    }
}

public class Class_Object_Constructor_1 {
    public static void main(String[] args) {
        PizzaSystem p1 = new PizzaSystem("Margherrita", 15, 459);
        PizzaSystem p2 = new PizzaSystem("7 Cheese", 12, 359);
        PizzaSystem p3 = new PizzaSystem("Paneer Makhani", 15, 459, 3, true, true);
        PizzaSystem p4 = new PizzaSystem("Margherrita", 15, 459);
        PizzaSystem p5 = new PizzaSystem("Margherrita", 15, 459);
        p1.displayPizza();

        p1.comparePrice(p5);
    }
}