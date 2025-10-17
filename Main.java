//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        static int orderNumber = 1000;
        double price = 10.0d;
        final double seniorDiscount = 2.0d; // flat discount amount
        int quantity;
        boolean seniorCitizen;
        double orderAmount;

        public void generateOrderBill() {
            // Step 1: Generate New Order Number
            orderNumber++;

            // Step 2: Compute Order Amount using price & quantity
            orderAmount = price * quantity;

            // Step 3: Apply discount if customer is a senior citizen
            double discountApplied = 0.0d;
            if (seniorCitizen) {
                discountApplied = seniorDiscount;
                orderAmount -= discountApplied;
            }

            // Step 4: Print order details
            System.out.println("\nOrder number: " + orderNumber);
            System.out.println("Quantity: " + quantity);
            System.out.println("Your total is: " + orderAmount);
        }

        public static void main(String[] args) {
            Main customer1 = new Main();
            customer1.seniorCitizen = true;
            customer1.quantity = 2;
            customer1.generateOrderBill();

            Main customer2 = new Main();
            customer2.seniorCitizen = false;
            customer2.quantity = 3;
            customer2.generateOrderBill();

            Main customer3 = new Main();
            customer3.seniorCitizen = true;
            customer3.quantity = 1;
            customer3.generateOrderBill();
        }
    }
