import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileExpenseStorage implements ExpenseStorage {
    private final Path file = Path.of("expenses.csv");

    @Override
    public List<Expense> load() throws IOException {
        List<Expense> expenses = new ArrayList<>();
        if (!Files.exists(file)) {
            return expenses;
        }
        for (String line : Files.readAllLines(file)) {
            String[] p = line.split(",", 4);
            expenses.add(new Expense(new BigDecimal(p[0]), Category.valueOf(p[1]),
                    LocalDate.parse(p[2]), p[3]));
        }
        return expenses;
    }

    @Override
    public void save(List<Expense> expenses) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Expense e : expenses) {
            lines.add(e.getAmount().toPlainString() + "," + e.getCategory() + ","
                    + e.getDate() + "," + e.getDescription());
        }
        Files.write(file, lines);
    }
}
