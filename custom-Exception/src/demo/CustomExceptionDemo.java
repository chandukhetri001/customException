package demo;

class AgeTooLowException extends Exception {
    public AgeTooLowException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {

    static void checkAge(int age) throws AgeTooLowException {
        if (age < 18) {
            throw new AgeTooLowException("Age must be at least 18. Provided: " + age);
        } else {
            System.out.println("Age is valid: " + age);
        }
    }

    public static void main(String[] args) {
        int[] testAges = {15, 20, 17, 25};

        for (int age : testAges) {
            try {
                checkAge(age);
            } catch (AgeTooLowException e) {
                System.out.println("Exception caught: " + e.getMessage());
            }
        }

        System.out.println("Program finished.");
    }
}
