import java.math.BigDecimal;

public class BankAccount {
    private final String owner;
    private BigDecimal balance = BigDecimal.ZERO;

    public BankAccount(String owner) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Укажите владельца счёта");
        }
        this.owner = owner;
    }

    public void deposit(BigDecimal amount) {
        requirePositive(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        requirePositive(amount);
        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        balance = balance.subtract(amount);
    }

    public String getInfo() {
        return owner + ", баланс: " + balance.toPlainString();
    }

    private static void requirePositive(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
    }

    public static void main(String[] args) {
        BankAccount first = new BankAccount("Анна");
        BankAccount second = new BankAccount("Иван");

        first.deposit(new BigDecimal("1500.50"));
        second.deposit(new BigDecimal("900"));
        System.out.println(first.getInfo());
        first.withdraw(new BigDecimal("250.25"));
        System.out.println(first.getInfo());
        System.out.println(second.getInfo());

        try {
            second.withdraw(new BigDecimal("1000"));
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }
}
