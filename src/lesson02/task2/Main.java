package lesson02.task2;

public class Main {
    public static void main(String[] args) {
        BankAccount alice = new BankAccount("001", "Алиса", 1000.0);
        BankAccount bob   = new BankAccount("002", "Боб",   500.0);

        System.out.println("До операций:");
        System.out.println("  " + alice);
        System.out.println("  " + bob);

        try {
            alice.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }

        try {
            alice.withdraw(5000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка списания: " + e.getMessage()
                    + " (не хватает " + e.getShortfall() + ")");
        }

        try {
            alice.transfer(bob, 2000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }

        System.out.println("\nПосле неудачных операций (балансы не изменились):");
        System.out.println("  " + alice);
        System.out.println("  " + bob);

        try {
            alice.transfer(bob, 300);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }
        System.out.println("\nПосле успешного перевода 300:");
        System.out.println("  " + alice);
        System.out.println("  " + bob);

        try {
            alice.deposit(100);
            alice.withdraw(100);
            System.out.println("После пополнения и снятия по 100: " + alice);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        for (BankAccount recipient : new BankAccount[] {alice, null}) {
            try {
                alice.transfer(recipient, 10);
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                System.out.println("Ошибка перевода: " + e.getMessage());
            }
        }
    }
}
