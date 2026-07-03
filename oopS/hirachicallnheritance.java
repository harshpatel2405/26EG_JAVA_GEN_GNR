class pizza{
    String name;
    int size;
    double price;

    pizza(String name, int size, double price){
        this.name = name;
        this.size = size;
        this.price = price;
    }

    void displaypizza(){
        System.out.println("Name : "+name );
        System.out.println("Size : "+size);
        System.out.println("Price : "+price);
    }
}

class vegpizza extends pizza{
    boolean haspanner;

    vegpizza(String name, int size, double price, boolean haspanner){
        super(name, size, price); //constructer gets called
        this.haspanner = haspanner;

    }

    void displayvegpizza(){
        displaypizza();
        System.out.println("has Panner : " + ((haspanner ? "YES" : "NO")) + "\n");
    }
}

class cheesepizza extends pizza{
    boolean hasextracheese;
    String cheesetype;

    cheesepizza(String name, int size, double price, boolean hasextracheese, String cheesetype){
        super(name, size, price);
        this.hasextracheese = hasextracheese;
        this.cheesetype = cheesetype;
    }

    void displaycheesepizza()
    {
       displaypizza();
        System.out.println("Has Extra Cheese : " + ((hasextracheese ? "YES" : "NO")));
        System.out.println("Cheese Type : " + cheesetype + "\n");
    }
}

public class hirachicallnheritance{

    public static void main(String [] args){
        vegpizza v = new vegpizza("panner makhani", 15, 789,true);
        cheesepizza c = new cheesepizza("merrgreta", 15, 1049, true, "mozzerela");

        v.displayvegpizza();
        c.displaycheesepizza();
    }
}