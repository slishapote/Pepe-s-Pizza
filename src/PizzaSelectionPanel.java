import javax.swing.*;
import java.awt.*;

public class PizzaSelectionPanel {
    private JPanel panel;
    private JComboBox<String> sizeBox;
    private JComboBox<String> crustBox;
    private JCheckBox cheeseBox, pepperoniBox, mushroomBox, onionBox, oliveBox, sausageBox;
    private JComboBox<String> sauceBox;
    private JSpinner quantitySpinner;
    private JLabel totalLabel;
    private JTextArea orderSummaryArea;
    private JButton addButton, submitButton;

    private final int SMALL_PRICE = 8;
    private final int MEDIUM_PRICE = 10;
    private final int LARGE_PRICE = 12;

    private final int TOPPING_PRICE = 2;
    private final int SAUCE_PRICE = 1;

    private OrderManager orderManager;

    public PizzaSelectionPanel(PizzaOrderApp app, OrderManager orderManager) {
        this.orderManager = orderManager;

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("🍕 Customize Your Pizza:"));

        sizeBox = new JComboBox<>(new String[]{"Small ($8)", "Medium ($10)", "Large ($12)"});
        crustBox = new JComboBox<>(new String[]{"Thin", "Thick", "Stuffed"});
        sauceBox = new JComboBox<>(new String[]{"Tomato", "Alfredo", "Barbecue", "Pesto"});

        panel.add(new JLabel("Size:"));
        panel.add(sizeBox);

        panel.add(new JLabel("Crust:"));
        panel.add(crustBox);

        panel.add(new JLabel("Sauce (+$1):"));
        panel.add(sauceBox);

        panel.add(new JLabel("Toppings (+$2 each):"));
        cheeseBox = new JCheckBox("Extra Cheese");
        pepperoniBox = new JCheckBox("Pepperoni");
        mushroomBox = new JCheckBox("Mushrooms");
        onionBox = new JCheckBox("Onions");
        oliveBox = new JCheckBox("Olives");
        sausageBox = new JCheckBox("Sausage");

        panel.add(cheeseBox);
        panel.add(pepperoniBox);
        panel.add(mushroomBox);
        panel.add(onionBox);
        panel.add(oliveBox);
        panel.add(sausageBox);

        panel.add(new JLabel("Quantity:"));
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        panel.add(quantitySpinner);

        totalLabel = new JLabel("Pizza Total: $0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(totalLabel);

        addButton = new JButton("Add to My Order");
        submitButton = new JButton("Submit Full Order");
        panel.add(addButton);
        panel.add(submitButton);

        // Order Summary Box
        orderSummaryArea = new JTextArea(8, 30);
        orderSummaryArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(orderSummaryArea);
        panel.add(new JLabel("Order Summary:"));
        panel.add(scrollPane);

        // Add Button Action
        addButton.addActionListener(e -> {
            int cost = calculatePizzaCost();
            String description = buildPizzaDescription();
            orderManager.addPizza(description, cost);
            updateSummary();
        });

        // Submit Button Action
        submitButton.addActionListener(e -> {
            if (orderManager.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "No pizzas in your order!");
            } else {
                JOptionPane.showMessageDialog(panel,
                        "✅ Final Order Submitted!\n\n" + orderManager.getOrderSummary());
            }
        });
    }

    private int calculatePizzaCost() {
        int basePrice = switch (sizeBox.getSelectedIndex()) {
            case 0 -> SMALL_PRICE;
            case 1 -> MEDIUM_PRICE;
            case 2 -> LARGE_PRICE;
            default -> 0;
        };

        int toppingsCost = 0;
        if (cheeseBox.isSelected()) toppingsCost += TOPPING_PRICE;
        if (pepperoniBox.isSelected()) toppingsCost += TOPPING_PRICE;
        if (mushroomBox.isSelected()) toppingsCost += TOPPING_PRICE;
        if (onionBox.isSelected()) toppingsCost += TOPPING_PRICE;
        if (oliveBox.isSelected()) toppingsCost += TOPPING_PRICE;
        if (sausageBox.isSelected()) toppingsCost += TOPPING_PRICE;

        int sauceCost = SAUCE_PRICE;
        int quantity = (int) quantitySpinner.getValue();

        int total = (basePrice + toppingsCost + sauceCost) * quantity;
        totalLabel.setText("Pizza Total: $" + total);
        return total;
    }

    private String buildPizzaDescription() {
        String size = (String) sizeBox.getSelectedItem();
        String crust = (String) crustBox.getSelectedItem();
        String sauce = (String) sauceBox.getSelectedItem();
        int quantity = (int) quantitySpinner.getValue();

        StringBuilder toppings = new StringBuilder();
        if (cheeseBox.isSelected()) toppings.append("Cheese, ");
        if (pepperoniBox.isSelected()) toppings.append("Pepperoni, ");
        if (mushroomBox.isSelected()) toppings.append("Mushrooms, ");
        if (onionBox.isSelected()) toppings.append("Onions, ");
        if (oliveBox.isSelected()) toppings.append("Olives, ");
        if (sausageBox.isSelected()) toppings.append("Sausage, ");
        if (toppings.length() == 0) toppings.append("No Toppings");

        return quantity + "x " + size + " | Crust: " + crust + " | Sauce: " + sauce +
                " | Toppings: " + toppings;
    }

    private void updateSummary() {
        orderSummaryArea.setText(orderManager.getOrderSummary());
    }

    public JPanel getPanel() {
        return panel;
    }
}
