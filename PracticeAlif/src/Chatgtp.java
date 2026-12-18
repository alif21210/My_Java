import java.util.Scanner;
import java.net.Socket;
import java.io.IOException;

// Custom Exception 1
class InvalidAmountException extends RuntimeException {
    InvalidAmountException(String message) {
        super(message);
    }
}

// Custom Exception 2
class InsufficientBalanceException extends RuntimeException {
    InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Chatgtp {

    static void processPayment(double balance, double amount) {

        Socket socket = null;

        try {
            // Open bank gateway connection
            socket = new Socket("localhost", 5000);

            System.out.println("Bank connection opened.");

            // Check payment amount
            if (amount <= 0) {
                throw new InvalidAmountException(
                        "Payment amount must be greater than zero!"
                );
            }

            // Check wallet balance
            if (balance < amount) {
                throw new InsufficientBalanceException(
                        "Insufficient wallet balance!"
                );
            }

            // Successful payment
            balance = balance - amount;

            System.out.println("Payment successful!");
            System.out.println("Remaining balance: " + balance);

        }

        catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        catch (IOException e) {
            System.out.println("Network Error: " + e.getMessage());
        }

        catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }

        finally {
            try {
                if (socket != null) {
                    socket.close();
                    System.out.println("Bank connection closed.");
                }
            }
            catch (IOException e) {
                System.out.println("Connection closing failed.");
            }

            System.out.println("Transaction process finished.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter wallet balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter payment amount: ");
        double amount = sc.nextDouble();

        processPayment(balance, amount);

        sc.close();
    }
}