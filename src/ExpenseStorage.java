import java.io.IOException;
import java.util.List;

public interface ExpenseStorage {
    List<Expense> load() throws IOException;
    void save(List<Expense> expenses) throws IOException;
}
