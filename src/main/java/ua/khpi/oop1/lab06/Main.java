package ua.khpi.oop1.lab06;
import java.util.Scanner;


public class Main {
    static int input_unit(Scanner scanner) {
        System.out.println("Choose the temperature unit:\n" +
                "1. Celsius\n" +
                "2. Fahrenheit\n" +
                "3. Kelvin\n" +
                "\n" +
                "Your choice:");
        int unit = scanner.nextInt();
        return unit;

    }


    static double input_temperature(Scanner scanner) {
        System.out.println("Enter temperature:");
        double temperature = scanner.nextDouble();

        return temperature;


    }

    static int convert_to(Scanner scanner) {
        System.out.println("Choose the convert unit:\n" +
                "1. Celsius\n" +
                "2. Fahrenheit\n" +
                "3. Kelvin\n" +
                "\n" +
                "Your choice:");
        int convert = scanner.nextInt();
        return convert;
    }

    static boolean isValidTemperature(double temperature, int unit) {
        if (!Double.isFinite(temperature)) {
            return false;
        }
        if (unit == 1) {
            return temperature >= -273.15;
        } else if (unit == 2) {
            return temperature >= -459.67;
        } else if (unit == 3) {
            return temperature >= 0;
        } else return false;


    }

    static double convertToCelsius(int unit, double temperature) {
        if (unit == 2) {
            double Celsius = (temperature - 32) * 5 / 9;
            return Celsius;
        } else if (unit == 3) {
            double Celsius = temperature - 273.15;
            return Celsius;
        } else if (unit == 1) {
            return temperature;
        } else return Double.NaN;

    }

    static double convertToKelvin(int unit, double temperature) {
        if (unit == 1) {
            double kelvin = temperature + 273.15;
            return kelvin;
        } else if (unit == 2) {
            double kelvin = convertToCelsius(2, temperature) + 273.15;
            return kelvin;
        } else if (unit == 3) {
            double kelvin = temperature;
            return kelvin;
        } else return Double.NaN;

    }

    static double convertToFahrenheit(int unit, double temperature) {

        if (unit == 2) {
            return temperature;
        } else if (unit == 1) {
            double fahernet = temperature * 9 / 5 + 32;
            return fahernet;
        } else if (unit == 3) {
            double fahernet = convertToCelsius(3, temperature) * 9 / 5 + 32;
            return fahernet;
        } else return Double.NaN;

    }

    static void display_result(double result, int convert) {

        System.out.println("===== Conversion Result =====");

        if (convert == 1) {
            System.out.println("Celsius: " + result + " °C");
        } else if (convert == 2) {
            System.out.println("Fahrenheit: " + result + " °F");
        } else {
            System.out.println("Kelvin: " + result + " K");

        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int unit = input_unit(scanner);
        double temperateur = input_temperature(scanner);
        int convert = convert_to(scanner);

        if (unit < 1 || unit > 3 || convert < 1 || convert > 3) {
            System.out.println("Invalid unit!");
            return;
        }

        if (!isValidTemperature(temperateur, unit)) {
            System.out.println("Invalid temperature!");
            return;
        }

        if (unit == convert) {
            System.out.println("You have entered the same unit!");
            return;
        }

        double result;

        if (convert == 1) {
            result = convertToCelsius(unit, temperateur);
        }
        else if (convert == 2) {
            result = convertToFahrenheit(unit, temperateur);
        }
        else {
            result = convertToKelvin(unit, temperateur);
        }

        display_result(result, convert);
    }

}

