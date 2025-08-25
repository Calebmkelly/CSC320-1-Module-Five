import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperature {
    public static void main(String[] args) {
        // Create ArrayLists to store the days of the week and their corresponding temperatures
        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temperatures = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Array of week days for input prompts
        String[] weekDays = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // Loop through each day of the week to collect temperature data from the user
        for (String day : weekDays) {
            double temp = 0;
            boolean valid = false;
            // Keep prompting until a valid temperature is entered
            while (!valid) {
                System.out.print("Enter the average temperature for " + day + ": ");
                if (scanner.hasNextDouble()) {
                    temp = scanner.nextDouble();
                    valid = true;
                } else {
                    System.out.println("Invalid input. Please enter a valid number.");
                    scanner.next(); // consume invalid input
                }
            }
            days.add(day); // Store the day
            temperatures.add(temp); // Store the temperature
            scanner.nextLine(); // consume the rest of the line
        }

        // Consume the leftover newline character after reading numbers
        scanner.nextLine();

        // Main loop to prompt user for commands
        while (true) {
            System.out.print("Type a day (e.g., Monday) to see its temperature, or 'week' to see all and the average: ");
            String input = scanner.nextLine().trim(); // Read user input

            // If user enters 'week', display all temperatures and the weekly average
            if (input.equalsIgnoreCase("week")) {
                double sum = 0;
                System.out.println("Temperatures for the week:");
               
                // Loop through all days and print their temperatures
                for (int i = 0; i < days.size(); i++) {
                    System.out.println(days.get(i) + ": " + temperatures.get(i));
                    sum += temperatures.get(i); // Add to sum for average calculation
                }

                // Calculate weekly average
                double average = sum / temperatures.size(); 
                System.out.printf("Weekly average temperature: %.2f\n", average);
                break; // Exit the loop after displaying the week summary

            } else {
                // Check if the input matches any day of the week
                int index = -1;
                for (int i = 0; i < days.size(); i++) {
                    if (days.get(i).equalsIgnoreCase(input)) {
                        index = i;
                        break;
                    }
                }

                // If a valid day is entered, display its temperature
                if (index != -1) {
                    System.out.println(days.get(index) + ": " + temperatures.get(index));
                } else {
                    // Handle invalid input
                    System.out.println("Invalid input. Please enter a valid day or 'week'.");
                }
            }
        }

        // Close the scanner 
        scanner.close();
    }
}