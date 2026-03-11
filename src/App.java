import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class App {
    
    public static void loadExpenses(ArrayList<Expenses> expenses) {
        try (Scanner fileScanner = new Scanner(new File("expenses.txt"))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 2) {
                expenses.add(new Expenses(parts[0], Double.parseDouble(parts[1])));
                }
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("No saved data found, starting fresh.");
        }
    }

    public static void saveExpenses(ArrayList<Expenses> expenses) {
        try (FileWriter writer = new FileWriter("expenses.txt")) {
            for (Expenses exp : expenses) {
                writer.write(exp.name + "," + exp.amount + "\n");
                }
            System.out.println("Data saved to expenses.txt");
            } 
        catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            }
    }
    public static void main(String[] args) {
        ArrayList<Expenses> expenses = new ArrayList<>();
        loadExpenses(expenses);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an option from th emenu: \n1.Add | 2. View All Expenses | 3. Show Total Spent | 4. Exit |");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Amount: ");
                try {
                double amount = Double.parseDouble(scanner.nextLine());
                expenses.add(new Expenses(name, amount));
                System.out.println("Expense added!");
                    } 
                catch (NumberFormatException e) {
                System.out.println("Invalid amount! Please enter a number.");
                }
            }
            else if (choice.equals("2")) {
                for (Expenses exp : expenses) {
                    System.out.println(exp.name + ": $" + exp.amount);
                }
                }
            else if (choice.equals("3")) {
                double total = 0;
                for (Expenses exp : expenses) {
                total += exp.amount; 
                    }
                System.out.println("--- Total Spending: $" + total + " ---");
            }
            else if (choice.equals("4")) {
                saveExpenses(expenses);
                running = false;
                }
             }
            scanner.close();
        }
    }