package helper;

import java.util.InputMismatchException;
import java.util.Scanner;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputHelper {

    // Reads a valid integer
    public static int readInt(Scanner input, String message) {

        while (true) {

            try {

                System.out.print(message);
                int value = input.nextInt();
                input.nextLine();

                return value;

            } catch (InputMismatchException e) {

                System.out.println("Invalid input. Please enter a whole number.");
                input.nextLine();

            }

        }

    }

    // Reads a valid double
    public static double readDouble(Scanner input, String message) {

        while (true) {

            try {

                System.out.print(message);
                double value = input.nextDouble();
                input.nextLine();

                return value;

            } catch (InputMismatchException e) {

                System.out.println("Invalid input. Please enter a valid number.");
                input.nextLine();

            }

        }

    }

    // Reads a non-empty string
    public static String readString(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            if (!value.isEmpty()) {

                return value;

            }

            System.out.println("Input cannot be empty.");

        }

    }
    
    // Reads a string with a maximum length for Id validation (our db only accepts 4 charactered Id)
    public static String readString(Scanner input, String message, int maxLength) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            if (value.isEmpty()) {

                System.out.println("Input cannot be empty.");
                continue;

            }

            if (value.length() > maxLength) {

                System.out.println("Maximum length is " + maxLength + " characters.");
                continue;

            }

            return value;

        }

    }
    
    // Reads a Yes/No confirmation
    public static boolean confirmYesNo(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String answer = input.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {

                return true;

            }

            if (answer.equalsIgnoreCase("N")) {

                return false;

            }

            System.out.println("Invalid input. Please enter Y or N.");

        }

    }
    


    // Reads a valid date in yyyy-mm-dd format
    public static String readDate(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String date = input.nextLine().trim();

            try {

                LocalDate.parse(date);

                return date;

            } catch (DateTimeParseException e) {

                System.out.println("Invalid date. Use yyyy-mm-dd.");

            }

        }

    }
    
    
 // Reads a valid date in yyyy-mm-dd format or empty if fire date is not assigned
    public static String readOptionalDate(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String date = input.nextLine().trim();

            if (date.isBlank()) {
                return null;
            }

            try {

                LocalDate.parse(date);

                return date;

            } catch (DateTimeParseException e) {

                System.out.println("Invalid date. Use yyyy-mm-dd.");

            }

        }

    }
    
 // Reads a valid boolean value
    public static boolean readBoolean(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            if (value.equalsIgnoreCase("true")) {

                return true;

            }

            if (value.equalsIgnoreCase("false")) {

                return false;

            }

            System.out.println("Invalid input. Please enter true or false.");

        }

    }
    
 // Reads a positive integer
    public static int readPositiveInt(Scanner input, String message) {

        while (true) {

            int value = readInt(input, message);

            if (value >= 0) {

                return value;

            }

            System.out.println("Value cannot be negative.");

        }

    }
    
 // Reads a positive decimal number
    public static double readPositiveDouble(Scanner input, String message) {

        while (true) {

            double value = readDouble(input, message);

            if (value >= 0) {

                return value;

            }

            System.out.println("Value cannot be negative.");

        }

    }
    
 

}