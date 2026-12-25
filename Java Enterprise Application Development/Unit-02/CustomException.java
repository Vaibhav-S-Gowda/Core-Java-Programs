// Custom checked exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}

class ATM {
    private double balance;

    ATM(double balance) {
        this.balance = balance;
    }

    // Raises the exception — does not catch it
    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                    "Insufficient balance for withdrawal of " + amount);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Balance: " + balance);
    }
}

class Bank {
    // Catches the exception raised by ATM
    void processWithdrawal(ATM atm, double amount) {
        try {
            atm.withdraw(amount);
        } catch (InsufficientFundsException e) {
            System.out.println("Bank caught exception: " + e.getMessage());
        }
    }
}

public class CustomException {
    public static void main() {
        ATM atm = new ATM(5000);
        Bank bank = new Bank();

        bank.processWithdrawal(atm, 3000);   // succeeds
        bank.processWithdrawal(atm, 10000);  // triggers the exception
    }
}