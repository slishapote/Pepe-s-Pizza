import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class PizzaSelectionForm {
    private JPanel mainPanel;
    private JButton veggieButton;
    private JButton hawaiianButton;
    private JButton meatLoverButton;
    private JButton supremeGarlicButton;
    private JPanel PizzaOptions;
    private JPanel Left;
    private JComboBox<String> crustTypeComboBox;
    private JComboBox<String> sauceTypeComboBox;
    private JCheckBox cheeseCheckBox;
    private JCheckBox pepperoniCheckBox;
    private JCheckBox sausageCheckBox;
    private JCheckBox hamCheckBox;
    private JCheckBox baconCheckBox;
    private JCheckBox pineappleCheckBox;
    private JCheckBox mushroomsCheckBox;
    private JCheckBox olivesCheckBox;
    private JCheckBox onionsCheckBox;
    private JCheckBox peppersCheckBox;
    private JSpinner quantitySpinner;
    private JButton addToOrderButton;
    private JTextArea orderSummaryTextArea;
    private JButton finishOrderButton;
    private JPanel Right;
    private JLabel totalLabel;

      // Pizza pricing
        private final double BASE_PRICE = 8.99;
        private final double TOPPING_PRICE = 0.99;
        private final double SPECIALTY_UPCHARGE = 2.00;

        private String customerName;
        private String customerAddress;
        private String customerPhone;

        private List<String> orderItems = new ArrayList<>();
        private double totalCost = 0.0;

        private DecimalFormat df = new DecimalFormat("$0.00");

        public PizzaSelectionForm(String name, String address, String phone) {
            this.customerName = name;
            this.customerAddress = address;
            this.customerPhone = phone;

            mainPanel.setPreferredSize(new Dimension(800,600));

            // Set up crust and sauce options
            crustTypeComboBox.setModel(new DefaultComboBoxModel<>(new String[]{"Thin", "Regular", "Thick"}));
            sauceTypeComboBox.setModel(new DefaultComboBoxModel<>(new String[]{"Marinara", "BBQ", "Ranch", "Pesto"}));

            // Set up quantity spinner
            quantitySpinner.setModel(new SpinnerNumberModel(1, 1, 10, 1));

            // Set up specialty buttons
            hawaiianButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectHawaiianPizza();
                }
            });

            veggieButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectVeggiePizza();
                }
            });

            meatLoverButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectMeatLoverPizza();
                }
            });

            supremeGarlicButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    selectSupremeGarlicPizza();
                }
            });

            // Add to order button
            addToOrderButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    addPizzaToOrder();
                }
            });

            // Finish order button
            finishOrderButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    finishOrder();
                }
            });

            // Update total when quantity changes
            quantitySpinner.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    updateCurrentPizzaPrice();
                }
            });

            // Update price when toppings change
            ActionListener toppingListener = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updateCurrentPizzaPrice();
                }
            };

            cheeseCheckBox.addActionListener(toppingListener);
            pepperoniCheckBox.addActionListener(toppingListener);
            mushroomsCheckBox.addActionListener(toppingListener);
            onionsCheckBox.addActionListener(toppingListener);
            sausageCheckBox.addActionListener(toppingListener);
            baconCheckBox.addActionListener(toppingListener);
            olivesCheckBox.addActionListener(toppingListener);
            peppersCheckBox.addActionListener(toppingListener);
            pineappleCheckBox.addActionListener(toppingListener);
            hamCheckBox.addActionListener(toppingListener);

            // Initialize the order summary
            updateOrderSummary();
        }

        private void selectHawaiianPizza() {
            clearAllToppings();
            pineappleCheckBox.setSelected(true);
            hamCheckBox.setSelected(true);
            cheeseCheckBox.setSelected(true);
        }

        private void selectVeggiePizza() {
            clearAllToppings();
            cheeseCheckBox.setSelected(true);
            mushroomsCheckBox.setSelected(true);
            onionsCheckBox.setSelected(true);
            olivesCheckBox.setSelected(true);
            peppersCheckBox.setSelected(true);
        }

        private void selectMeatLoverPizza() {
            clearAllToppings();
            cheeseCheckBox.setSelected(true);
            pepperoniCheckBox.setSelected(true);
            sausageCheckBox.setSelected(true);
            baconCheckBox.setSelected(true);
            hamCheckBox.setSelected(true);
        }

        private void selectSupremeGarlicPizza() {
            clearAllToppings();
            cheeseCheckBox.setSelected(true);
            pepperoniCheckBox.setSelected(true);
            sausageCheckBox.setSelected(true);
            mushroomsCheckBox.setSelected(true);
            onionsCheckBox.setSelected(true);
            olivesCheckBox.setSelected(true);
        }

        private void clearAllToppings() {
            cheeseCheckBox.setSelected(false);
            pepperoniCheckBox.setSelected(false);
            mushroomsCheckBox.setSelected(false);
            onionsCheckBox.setSelected(false);
            sausageCheckBox.setSelected(false);
            baconCheckBox.setSelected(false);
            olivesCheckBox.setSelected(false);
            peppersCheckBox.setSelected(false);
            pineappleCheckBox.setSelected(false);
            hamCheckBox.setSelected(false);
        }

        private void updateCurrentPizzaPrice() {
            int quantity = (Integer) quantitySpinner.getValue();
            int toppingCount = getSelectedToppingCount();
            double pizzaPrice = (BASE_PRICE + (toppingCount * TOPPING_PRICE)) * quantity;
            totalLabel.setText("Current: " + df.format(pizzaPrice));
        }

        private int getSelectedToppingCount() {
            int count = 0;
            if (cheeseCheckBox.isSelected()) count++;
            if (pepperoniCheckBox.isSelected()) count++;
            if (mushroomsCheckBox.isSelected()) count++;
            if (onionsCheckBox.isSelected()) count++;
            if (sausageCheckBox.isSelected()) count++;
            if (baconCheckBox.isSelected()) count++;
            if (olivesCheckBox.isSelected()) count++;
            if (peppersCheckBox.isSelected()) count++;
            if (pineappleCheckBox.isSelected()) count++;
            if (hamCheckBox.isSelected()) count++;
            return count;
        }

        private void addPizzaToOrder() {
            int quantity = (Integer) quantitySpinner.getValue();
            int toppingCount = getSelectedToppingCount();
            double pizzaPrice = (BASE_PRICE + (toppingCount * TOPPING_PRICE)) * quantity;

            // Build pizza description
            StringBuilder pizzaDesc = new StringBuilder();
            pizzaDesc.append(quantity).append(" x ");
            pizzaDesc.append(crustTypeComboBox.getSelectedItem()).append(" crust, ");
            pizzaDesc.append(sauceTypeComboBox.getSelectedItem()).append(" sauce");

            if (toppingCount > 0) {
                pizzaDesc.append(" with ");
                if (cheeseCheckBox.isSelected()) pizzaDesc.append("cheese, ");
                if (pepperoniCheckBox.isSelected()) pizzaDesc.append("pepperoni, ");
                if (mushroomsCheckBox.isSelected()) pizzaDesc.append("mushrooms, ");
                if (onionsCheckBox.isSelected()) pizzaDesc.append("onions, ");
                if (sausageCheckBox.isSelected()) pizzaDesc.append("sausage, ");
                if (baconCheckBox.isSelected()) pizzaDesc.append("bacon, ");
                if (olivesCheckBox.isSelected()) pizzaDesc.append("olives, ");
                if (peppersCheckBox.isSelected()) pizzaDesc.append("peppers, ");
                if (pineappleCheckBox.isSelected()) pizzaDesc.append("pineapple, ");
                if (hamCheckBox.isSelected()) pizzaDesc.append("ham, ");

                // Remove trailing comma
                pizzaDesc.setLength(pizzaDesc.length() - 2);
            }

            pizzaDesc.append(" - ").append(df.format(pizzaPrice));

            // Add to order
            orderItems.add(pizzaDesc.toString());
            totalCost += pizzaPrice;

            // Update order summary
            updateOrderSummary();

            // Reset for next pizza
            quantitySpinner.setValue(1);
            clearAllToppings();
        }

        private void updateOrderSummary() {
            StringBuilder summary = new StringBuilder();
            summary.append("Order for: ").append(customerName).append("\n");
            summary.append("Delivery to: ").append(customerAddress).append("\n");
            summary.append("Phone: ").append(customerPhone).append("\n\n");

            for (String item : orderItems) {
                summary.append(item).append("\n");
            }

            summary.append("\nTotal: ").append(df.format(totalCost));

            orderSummaryTextArea.setText(summary.toString());
        }

        private void finishOrder() {
            if (orderItems.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please add at least one pizza to your order.");
                return;
            }

            int response = JOptionPane.showConfirmDialog(null,
                    "Thank you for your order!\nTotal: " + df.format(totalCost) +
                            "\nWould you like to start a new order?",
                    "Order Complete", JOptionPane.YES_NO_OPTION);

            if (response == JOptionPane.YES_OPTION) {
                // Return to customer info form
                JFrame customerFrame = new JFrame("Pizza Order System");
                customerFrame.setContentPane(new CustomerInfoForm().getMainPanel());
                customerFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                customerFrame.pack();
                customerFrame.setVisible(true);

                // Close current window
                JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(mainPanel);
                currentFrame.dispose();
            } else {
                // Exit application
                System.exit(0);
            }
        }

        public JPanel getMainPanel() {
            return mainPanel;
        }
}

