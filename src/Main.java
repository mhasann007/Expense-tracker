import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        ExpenseManager manager = new ExpenseManager(new FileExpenseStorage());

        while (true) {
            System.out.println("\n1. Add  2. View  3. Delete  4. Total  5. Exit");
            switch (ask("Choice: ")) {
                case "1" -> add(manager);
                case "2" -> view(manager);
                case "3" -> delete(manager);
                case "4" -> System.out.println("Total: " + manager.getTotal().toPlainString());
                case "5" -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static void add(ExpenseManager manager) throws IOException {
        try {
            BigDecimal amount = new BigDecimal(ask("Amount: "));
            Category category = Category.valueOf(
                    ask("Category (FOOD, TRANSPORT, BILLS, SHOPPING, OTHER): ").toUpperCase());
            String description = ask("Description: ");
            manager.add(new Expense(amount, category, LocalDate.now(), description));
            System.out.println("Saved.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid amount or category. Nothing saved.");
        }
    }

    private static void view(ExpenseManager manager) {
        List<Expense> all = manager.getAll();
        if (all.isEmpty()) {
            System.out.println("No expenses yet.");
        }
        for (int i = 0; i < all.size(); i++) {
            System.out.println((i + 1) + ". " + all.get(i));
        }
    }

    private static void delete(ExpenseManager manager) throws IOException {
        view(manager);
        try {
            manager.delete(Integer.parseInt(ask("Number to delete: ")) - 1);
            System.out.println("Deleted.");
        } catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Invalid number.");
        }
    }
}
