import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("Nabaraj", 10000);

        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Choose Option : ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Deposit Amount : ");
                        double deposit = sc.nextDouble();

                        account.deposit(deposit);

                        break;

                    case 2:

                        System.out.print("Enter Withdraw Amount : ");
                        double withdraw = sc.nextDouble();

                        account.withdraw(withdraw);

                        break;

                    case 3:

                        account.showBalance();

                        break;

                    case 4:

                        System.out.println("Thank You!");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice.");

                }

            }

            catch (InputMismatchException e) {

                System.out.println("Please enter numbers only.");
                sc.nextLine();

            }

            catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            }

            catch (InsufficientBalanceException e) {

                System.out.println(e.getMessage());

            }

            catch (Exception e) {

                System.out.println("Unexpected Error : " + e.getMessage());

            }
            finally {

                System.out.println("Transaction Completed.");

            }

        }

    }

}