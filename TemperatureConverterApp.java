import java.util.Scanner;

public class TemperatureConverterApp {

    // Menu options
    private static final int OPTION_CELSIUS_TO_FAHRENHEIT = 1;
    private static final int OPTION_FAHRENHEIT_TO_CELSIUS = 2;
    private static final int OPTION_CELSIUS_TO_KELVIN = 3;
    private static final int OPTION_EXIT = 4;

    private static final int MIN_MENU_OPTION = OPTION_CELSIUS_TO_FAHRENHEIT;
    private static final int MAX_MENU_OPTION = OPTION_EXIT;

    // Conversion constants
    private static final double NINE = 9.0;
    private static final double FIVE = 5.0;
    private static final int FAHRENHEIT_OFFSET = 32;
    private static final double KELVIN_OFFSET = 273.15;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! Temperature Converter Application");

        boolean exitRequested = false;
        do {
            printMenu();
            int choice = readMenuChoice(scanner);

            switch (choice) {
                case OPTION_CELSIUS_TO_FAHRENHEIT:
                    processCelsiusToFahrenheit(scanner);
                    break;
                case OPTION_FAHRENHEIT_TO_CELSIUS:
                    processFahrenheitToCelsius(scanner);
                    break;
                case OPTION_CELSIUS_TO_KELVIN:
                    processCelsiusToKelvin(scanner);
                    break;
                case OPTION_EXIT:
                    System.out.println("bye");
                    exitRequested = true;
                    break;
                default:
                    // Should not be reached because readMenuChoice validates the range
                    System.out.println("Unexpected error. Please try again.");
                    break;
            }

            System.out.println(); // blank line before showing the menu again
        } while (!exitRequested);

        scanner.close();
    }

    // === Conversion methods (public for testing) ===

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * NINE / FIVE + FAHRENHEIT_OFFSET;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_OFFSET) * FIVE / NINE;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    // === Menu / input helpers ===

    private static void printMenu() {
        System.out.println("Choose a conversion option:");
        System.out.println(OPTION_CELSIUS_TO_FAHRENHEIT + " - Celsius to Fahrenheit");
        System.out.println(OPTION_FAHRENHEIT_TO_CELSIUS + " - Fahrenheit to Celsius");
        System.out.println(OPTION_CELSIUS_TO_KELVIN + " - Celsius to Kelvin");
        System.out.println(OPTION_EXIT + " - Exit");
        System.out.print("Enter your choice (" + MIN_MENU_OPTION + "-" + MAX_MENU_OPTION + "): ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(line);

                if (choice >= MIN_MENU_OPTION && choice <= MAX_MENU_OPTION) {
                    return choice;
                }

                System.out.print(
                        "Invalid choice. Please enter a number between "
                                + MIN_MENU_OPTION + " and " + MAX_MENU_OPTION + ": "
                );
            } catch (NumberFormatException ex) {
                System.out.print(
                        "Invalid input. Please enter a whole number between "
                                + MIN_MENU_OPTION + " and " + MAX_MENU_OPTION + ": "
                );
            }
        }
    }

    private static double readTemperature(Scanner scanner, String unitLabel) {
        while (true) {
            System.out.print("Enter temperature in " + unitLabel + ": ");
            String line = scanner.nextLine().trim();

            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException ex) {
                System.out.println(
                        "Invalid temperature value. Please enter a valid numeric value."
                );
            }
        }
    }

    // === Handlers for each option ===

    private static void processCelsiusToFahrenheit(Scanner scanner) {
        double celsius = readTemperature(scanner, "Celsius");
        double result = celsiusToFahrenheit(celsius);
        printResult(result, "°F");
    }

    private static void processFahrenheitToCelsius(Scanner scanner) {
        double fahrenheit = readTemperature(scanner, "Fahrenheit");
        double result = fahrenheitToCelsius(fahrenheit);
        printResult(result, "°C");
    }

    private static void processCelsiusToKelvin(Scanner scanner) {
        double celsius = readTemperature(scanner, "Celsius");
        double result = celsiusToKelvin(celsius);
        printResult(result, "K");
    }

    private static void printResult(double value, String unit) {
        System.out.println("Result: " + value + " " + unit);
    }
}
