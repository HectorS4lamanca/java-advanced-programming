package lab2advprog;

/*MUHAMMAD AZFAR MUIZ BIN AHMAD MAHDZIR*/

public class Book {
    
    //using private instance
    private String name;
    private double price;
    private int quantity;
    private double total;

    //constructor
    public Book(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.total = price * quantity;
    }

    //using public getter method
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal() {
        return total;
    }
    
}
