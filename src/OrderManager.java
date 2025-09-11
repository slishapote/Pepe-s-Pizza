import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private List<String> pizzas;
    private int totalCost;

    public OrderManager() {
        pizzas = new ArrayList<>();
        totalCost = 0;
    }

    public void addPizza(String description, int cost) {
        pizzas.add(description + " ($" + cost + ")");
        totalCost += cost;
    }

    public String getOrderSummary() {
        if (pizzas.isEmpty()) return "No pizzas added yet.";
        StringBuilder sb = new StringBuilder("Order Summary:\n");
        for (int i = 0; i < pizzas.size(); i++) {
            sb.append(i + 1).append(". ").append(pizzas.get(i)).append("\n");
        }
        sb.append("\nTotal: $").append(totalCost);
        return sb.toString();
    }

    public int getTotalCost() {
        return totalCost;
    }

    public boolean isEmpty() {
        return pizzas.isEmpty();
    }
}
