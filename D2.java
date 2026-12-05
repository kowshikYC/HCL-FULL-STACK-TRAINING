
interface Welcome {
    void display();
}

interface GST {
    double calculate(double price);
}

interface Bill {
    double calculate(double price, int quantity);
}

interface Discount {
    double calculate(double amount);
}

interface FinalAmount {
    double calculate(double amount);
}

public class D2 {
    public static void main(String[] args) {

        Welcome w = () -> System.out.println("Welcome to Online Shopping!");
        w.display();

        GST gst = price -> price * 0.18;
        double price = 1000;
        System.out.printf("18%% GST: %.2f%n", gst.calculate(price));

        Bill bill = (p, q) -> p * q;
        double total = bill.calculate(1000, 2);
        System.out.printf("Total Bill: %.2f%n", total);

        Discount discount = amount -> amount * 0.10;
        double discountAmount = discount.calculate(total);
        System.out.printf("10%% Discount: %.2f%n", discountAmount);

        FinalAmount payable = amount -> {
            double d = amount * 0.10;
            double finalAmount = amount - d;
            return finalAmount;
        };

        System.out.printf("Final Payable Amount: %.2f%n",
                          payable.calculate(total));
    }
}