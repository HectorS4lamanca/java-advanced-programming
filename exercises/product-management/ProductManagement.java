package labtest1;

import java.util.*;

public class ProductManagement {
    
        public static void main(String[] args) {
       
        addProducts();
        searchProduct();
        deleteProduct();
        displayAll();
        
    }
    
    private static TreeMap<Integer, Product> productMap = new TreeMap<>();
    
    private static Scanner sc = new Scanner(System.in);
    
        private static void addProducts() {
            System.out.println("===========Add Products===========");
            System.out.print("How many products to add > ");
            
            int count = Integer.parseInt(sc.nextLine());

            for (int i = 0; i < count; i++) {
                try {
                    System.out.print("Product ID " + (i+1) + " > ");
                    String userInputId = sc.nextLine();
                    int id = Integer.parseInt(userInputId);

                    System.out.print("Product name " + (i+1) + " > ");
                    String name = sc.nextLine();

                    double price;

                    while(true){
                        System.out.print("Product Price " + (i+1) + " > RM ");
                        price = Double.parseDouble(sc.nextLine());
                        if (price < 1.0) {
                            System.out.println("Please enter the correct product price. The product price must be at least RM 1.00");
                        } else {
                            System.out.println("-----------------------------");
                            break;
                        }
                    }

                    Product product = new Product(id, name, price);
                    productMap.put(id, product);

                } catch (NumberFormatException e) {
                    System.out.println("Please enter the correct product id");
                    i--; //reprint
                } 
            }
        }
    
        public static void searchProduct() {

         System.out.println("");
         System.out.println("===========Search(product id)===========");
            System.out.print("Enter product id to be searched > ");
            try {
                int id = Integer.parseInt(sc.nextLine());
                Product product = productMap.get(id);
                if (product != null) {
                    System.out.println("Product name > " + product.getProductName());
                    System.out.println("Product Price > RM " + product.getPrice());
                    
                    System.out.println("-----------------------------");
                    
                } else {
                    System.out.println("The product does not exist");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid product ID input.");
            }
        }
        
        public static void deleteProduct() { 

        System.out.println("");
        System.out.println("===========Delete(product id)===========");
        System.out.print("Enter product Id to be deleted > ");
        
        try{
            int id = Integer.parseInt(sc.nextLine());
            Product product = productMap.get(id);
            
            if (product != null) {
                
                productMap.remove(id);
                System.out.println("The product has been deleted");
                System.out.println("-----------------------------");
                
            } else {
                
                System.out.println("The product does not exist");
                System.out.println("-----------------------------");
            }
            
        } catch (NumberFormatException e) {
            
                System.out.println("Invalid product ID input.");
            }
    }
    
        private static void displayAll() {
        
        System.out.println("");
        System.out.println("=======All products sorted on product name =======");

        for (Map.Entry<Integer, Product> entry : productMap.entrySet()) {
            Product product = entry.getValue();
            System.out.println("Product name : " + product.getProductName() + "    Product ID: " + product.getProductId() + "    Product Price : RM " + product.getPrice());
        }
        
    }
}
