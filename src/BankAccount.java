public class BankAccount {

        private String accountHolder;
        private double balance;

        public BankAccount(String accountHolder, double balance) {
            this.accountHolder = accountHolder;
            this.balance = balance;
        }

        public void deposit(double amount) {

            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be greater than zero.");
            }

            balance += amount;
            System.out.println("Deposit Successful.");
        }

        public void withdraw(double amount) throws InsufficientBalanceException {

            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
            }

            if (amount > balance) {
                throw new InsufficientBalanceException("Insufficient Balance!");
            }

            balance -= amount;
            System.out.println("Withdrawal Successful.");
        }

        public void showBalance() {
            System.out.println("Current Balance : Rs. " + balance);
        }
    }
