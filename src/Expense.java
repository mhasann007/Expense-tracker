import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private final BigDecimal amount;
    private final Category category;
    private final LocalDate date;
    private final String description;

    public Expense(BigDecimal amount, Category category, LocalDate date, String description) {
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description.replace(",", " "); // commas would break the CSV file
    }

    public BigDecimal getAmount() { return amount; }
    public Category getCategory() { return category; }
    public LocalDate getDate() { return date; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return date + " | " + category + " | " + amount.toPlainString() + " | " + description;
    }
}
