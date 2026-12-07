import java.util.*;
import java.util.stream.Collectors;

class Order {
    private int orderId;
    private String customerName;
    private String product;
    private String category;
    private double amount;
    private String status;
    private String deliveryCity;

    public Order(int orderId, String customerName, String product, String category, 
                 double amount, String status, String deliveryCity) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.status = status;
        this.deliveryCity = deliveryCity;
    }


    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getProduct() { return product; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public String getStatus() { return status; }
    public String getDeliveryCity() { return deliveryCity; }

    @Override
    public String toString() {
        return String.format("Order[ID=%d, Customer=%s, Product=%s, Category=%s, Amount=%.2f, Status=%s, City=%s]",
                orderId, customerName, product, category, amount, status, deliveryCity);
    }
}

public class D3 {
    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(
            new Order(101, "Alice", "Laptop", "Electronics", 1200.00, "Delivered", "New York"),
            new Order(102, "Bob", "Headphones", "Electronics", 150.00, "Pending", "Chicago"),
            new Order(103, "Charlie", "Running Shoes", "Footwear", 90.00, "Delivered", "New York"),
            new Order(104, "Diana", "Coffee Maker", "Home Appliances", 85.00, "Cancelled", "Boston"),
            new Order(105, "Eve", "Smartphone", "Electronics", 800.00, "Delivered", "Chicago"),
            new Order(106, "Frank", "Winter Jacket", "Apparel", 200.00, "Delivered", "Boston")
        );

        System.out.println("--- 1. Filtered Orders (Amount > 100 & Delivered) ---");
        List<Order> filteredOrders = orders.stream()
                .filter(o -> o.getAmount() > 100 && "Delivered".equalsIgnoreCase(o.getStatus()))
                .collect(Collectors.toList());
        filteredOrders.forEach(System.out::println);

        System.out.println("\n--- 2. Orders Sorted by Amount ---");
        List<Order> sortedOrders = orders.stream()
                .sorted(Comparator.comparingDouble(Order::getAmount))
                .collect(Collectors.toList());
        sortedOrders.forEach(System.out::println);

        System.out.println("\n--- 3. Highest & Lowest Order Amounts ---");
        Optional<Order> highestOrder = orders.stream()
                .max(Comparator.comparingDouble(Order::getAmount));
        Optional<Order> lowestOrder = orders.stream()
                .min(Comparator.comparingDouble(Order::getAmount));

        highestOrder.ifPresent(o -> System.out.println("Highest Order: " + o.getAmount() + " (" + o.getProduct() + ")"));
        lowestOrder.ifPresent(o -> System.out.println("Lowest Order: " + o.getAmount() + " (" + o.getProduct() + ")"));

        double totalSales = orders.stream()
                .mapToDouble(Order::getAmount)
                .sum();
        System.out.printf("\n--- 4. Total Sales ---\n$%.2f\n", totalSales);

        long totalOrders = orders.stream().count();
        System.out.println("\n--- 5. Total Number of Orders ---\n" + totalOrders);

        System.out.println("\n--- 6a. Orders Grouped by Category ---");
        Map<String, List<Order>> ordersByCategory = orders.stream()
                .collect(Collectors.groupingBy(Order::getCategory));
        ordersByCategory.forEach((category, orderList) -> 
            System.out.println(category + ": " + orderList.size() + " order(s)")
        );

        System.out.println("\n--- 6b. Orders Grouped by City ---");
        Map<String, List<Order>> ordersByCity = orders.stream()
                .collect(Collectors.groupingBy(Order::getDeliveryCity));
        ordersByCity.forEach((city, orderList) -> 
            System.out.println(city + ": " + orderList.size() + " order(s)")
        );

        double averageAmount = orders.stream()
                .collect(Collectors.averagingDouble(Order::getAmount));
        System.out.printf("\n--- 7. Average Order Amount ---\n$%.2f\n", averageAmount);
    }
}
