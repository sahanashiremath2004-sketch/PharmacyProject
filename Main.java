import java.util.*;

// Medicine class
class Medicine {
    String name;
    double price;
    int quantity;

    Medicine(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }
}

// Billing class
class PharmacyBilling {
    ArrayList<Medicine> medicines = new ArrayList<>();

    void addMedicine(Medicine m) {
        medicines.add(m);
    }

    double calculateTotal() {
        double total = 0;
        for (Medicine m : medicines) {
            total += m.getTotal();
        }
        return total;
    }

    double applyDiscount(double total) {
        if (total > 1000) return total * 0.9; // 10% discount
        return total;
    }

    void displayInvoice() {
        System.out.println("\n----- PHARMACY BILL -----");
        for (Medicine m : medicines) {
            System.out.println(m.name + " | Price: " + m.price +
                    " | Qty: " + m.quantity +
                    " | Total: " + m.getTotal());
        }

        double total = calculateTotal();
        double finalAmount = applyDiscount(total);

        System.out.println("--------------------------");
        System.out.println("Total: " + total);
        System.out.println("Final (after discount): " + finalAmount);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PharmacyBilling bill = new PharmacyBilling();

        System.out.print("Enter number of medicines: ");
        int n = sc.nextInt();
        sc.nextLine(); // 🔥 IMPORTANT: clear buffer

        for (int i = 0; i < n; i++) {

            System.out.print("\nEnter medicine name: ");
            String name = sc.nextLine(); // ✅ allows spaces

            System.out.print("Enter price: ");
            while (!sc.hasNextDouble()) { // ✅ input validation
                System.out.print("Invalid input! Enter numeric price: ");
                sc.next();
            }
            double price = sc.nextDouble();

            System.out.print("Enter quantity: ");
            while (!sc.hasNextInt()) { // ✅ input validation
                System.out.print("Invalid input! Enter integer quantity: ");
                sc.next();
            }
            int qty = sc.nextInt();
            sc.nextLine(); // 🔥 clear buffer again

            bill.addMedicine(new Medicine(name, price, qty));
        }

        bill.displayInvoice();
        sc.close();
    }
}