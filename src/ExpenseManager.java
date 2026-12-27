import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

public class ExpenseManager {
    private final ExpenseStorage storage;
    private final List<Expense> expenses;

    public ExpenseManager(ExpenseStorage storage) throws IOException {
        this.storage = storage;
        this.expenses = storage.load();
    }

    public void add(Expense expense) throws IOException {
        expenses.add(expense);
        storage.save(expenses);
    }

    public void delete(int index) throws IOException {
        expenses.remove(index);
        storage.save(expenses);
    }

    public List<Expense> getAll() {
        return List.copyOf(expenses);
    }

    public BigDecimal getTotal() {
        return expenses.stream().map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
