import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Weekly Average Tax Withholding Calculator ===");
        System.out.println("Brackets:");
        System.out.println("  < $500      : 10%");
        System.out.println("  $500–<$1500 : 15%");
        System.out.println("  $1500–<$2500: 20%");
        System.out.println("  >= $2500    : 30%");
        System.out.println();
        System.out.println("Press Enter on an empty line to quit.");
        System.out.println();

        while (true) {
            System.out.print("Enter weekly income: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Goodbye!");
                break;
            }

            double income;
            try {
                income = Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number. Try again.\n");
                continue;
            }
            if (income < 0) {
                System.out.println("  Income cannot be negative. Try again.\n");
                continue;
            }

            double rate;
            if (income < 500.0) {
                rate = 0.10;
            } else if (income < 1500.0) {
                rate = 0.15;
            } else if (income < 2500.0) {
                rate = 0.20;
            } else {
                rate = 0.30;
            }

            double withholding = income * rate;

            System.out.printf("  Tax rate: %.0f%%%n", rate * 100);
            System.out.printf("  Weekly withholding: $%.2f%n%n", withholding);
        }

        sc.close();
    }
}
