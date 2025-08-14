import java.util.Scanner;

public class TemperatureConverter {

    public static double celsiusToFahrenheit(double c) {
        return (c * 9/5) + 32;
    }

    public static double celsiusToKelvin(double c) {
        return c + 273.15;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5/9;
    }

    public static double fahrenheitToKelvin(double f) {
        return (f - 32) * 5/9 + 273.15;
    }

    public static double kelvinToCelsius(double k) {
        return k - 273.15;
    }

    public static double kelvinToFahrenheit(double k) {
        return (k - 273.15) * 9/5 + 32;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double inputTemp;

        System.out.println("=== Temperature Converter ===");

        do {
            System.out.println("\nChoose conversion type:");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Celsius to Kelvin");
            System.out.println("3. Fahrenheit to Celsius");
            System.out.println("4. Fahrenheit to Kelvin");
            System.out.println("5. Kelvin to Celsius");
            System.out.println("6. Kelvin to Fahrenheit");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice != 0) {
                System.out.print("Enter temperature value: ");
                inputTemp = sc.nextDouble();

                switch (choice) {
                    case 1 -> System.out.println("Result: " + celsiusToFahrenheit(inputTemp) + " °F");
                    case 2 -> System.out.println("Result: " + celsiusToKelvin(inputTemp) + " K");
                    case 3 -> System.out.println("Result: " + fahrenheitToCelsius(inputTemp) + " °C");
                    case 4 -> System.out.println("Result: " + fahrenheitToKelvin(inputTemp) + " K");
                    case 5 -> System.out.println("Result: " + kelvinToCelsius(inputTemp) + " °C");
                    case 6 -> System.out.println("Result: " + kelvinToFahrenheit(inputTemp) + " °F");
                    default -> System.out.println("Invalid choice! Please try again.");
                }
            }
        } while (choice != 0);

        System.out.println("Thank you for using Temperature Converter!");
        sc.close();
    }
}
