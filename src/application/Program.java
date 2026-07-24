package application;

import model.entities.FileManagement;
import model.entities.Product;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) throws ParseException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Path file: ");
        String pathFile = scanner.next();
        scanner.close();

        String[] items = FileManagement.readFile(pathFile);

        if(items != null){
            List<String> itemsList = new ArrayList<String>();

            for(String item : items){
                String[] fields = item.split(",");
                String name = fields[0];
                double price = Double.parseDouble(fields[1].trim());
                int quantity = Integer.parseInt(fields[2].trim());

                Product product = new Product(name, price, quantity);
                itemsList.add(product.toString());
            }

            FileManagement.createNewFile(itemsList.toArray(String[]::new));
        }
    }
}
