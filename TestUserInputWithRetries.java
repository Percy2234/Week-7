import java.util.InputMismatchException;

class UserInput {

    UserInput() {

        // No attributes and so empty constructor.
    }

    // Print 'prompt' to console output, then obtain an int value from user input.
    // Keeps retrying if input isn't an int.
    int getInt(String prompt) {
        System.out.println(prompt);
        int value;
        while (true) {
            try {
                System.out.println("Enter an integer: ");
                value = In.nextInt();

                if (value < 0) {
                    throw new IllegalArgumentException("You must withdraw a positive amount!");
                }
                return value;

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                In.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("An error occurred: " + e.getMessage());
            }

            // TO-DO: Use In.nextInt() within a while loop, and handle
            // InputMismatchException

            // Fix this
        }
    }
}

class TestUserInputWithRetries {
    public static void main(String[] args) {
        UserInput input = new UserInput();
        int age = input.getInt("Enter you age (in years)");
        System.out.println("You're " + age + " years old");

    }
}