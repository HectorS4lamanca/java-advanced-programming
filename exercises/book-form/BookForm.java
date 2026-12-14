package lab2advprog;

/*MUHAMMAD AZFAR MUIZ BIN AHMAD MAHDZIR*/

import java.io.*;
import java.util.*;

public class BookForm {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        //yesOR no
        String choice;

        do {
            System.out.print("Input book name = ");
            String name = sc.nextLine();

            System.out.print("Input price = ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Input quantity = ");
            int quantity = Integer.parseInt(sc.nextLine());

            Book book = new Book(name, price, quantity);
            addBook(book);

            System.out.println("The total = " + book.getTotal());
            
            System.out.println("The current book has been saved successfully");
            System.out.println("");

            System.out.print("You want to add again (yes, no) = ");
            choice = sc.nextLine().toLowerCase();

        } while (choice.equals("yes"));

        System.out.println("Thank you");

        //search
        System.out.print("\nFind a book name = ");
        String searchName = sc.nextLine();
        
        searchBook(searchName);
        
    }

    //add
    public static void addBook(Book book) {
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("book.txt", true))) {
            
            writer.write(book.getName());
            writer.newLine();
            
            writer.write(String.valueOf(book.getPrice()));
            writer.newLine();
            
            writer.write(String.valueOf(book.getQuantity()));
            writer.newLine();
            
            writer.write(String.valueOf(book.getTotal()));
            writer.newLine();
            
        } catch (IOException e) {
            
            System.out.println("Error writing into file");
        }
        
    }

    //search (name.equalsIgnoreCase(target))
    public static void searchBook(String target) { 
        
        try (BufferedReader br = new BufferedReader(new FileReader("book.txt"))) {
            
            String Nameline;
            
            while ((Nameline = br.readLine()) != null) {
                
                //using name
                String name = Nameline;
                
                double price = Double.parseDouble(br.readLine());
                int quantity = Integer.parseInt(br.readLine());
                double total = Double.parseDouble(br.readLine());

                if (name.equalsIgnoreCase(target)) {
                    
                    System.out.println("Book is found");
                    System.out.println("Book = " + name);
                    System.out.println("Price = " + price);
                    System.out.println("Qty = " + quantity);
                    System.out.println("Total = " + total);
                    
                    return;
                }
            }
            
            System.out.println("Book is not found");
            
        } catch (IOException e) {
            
            System.out.println("Error reading book from file");
            
        }
    }
}
