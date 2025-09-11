import javax.swing.*;
import java.awt.*;

public class PizzaOrderApp {
    private JFrame frame;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private OrderManager orderManager;

    public PizzaOrderApp() {
        frame = new JFrame("Pizza Order System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        orderManager = new OrderManager();

        CustomerInfoPanel customerInfoPanel = new CustomerInfoPanel(this);
        PizzaSelectionPanel pizzaSelectionPanel = new PizzaSelectionPanel(this, orderManager);

        mainPanel.add(customerInfoPanel.getPanel(), "CustomerInfo");
        mainPanel.add(pizzaSelectionPanel.getPanel(), "PizzaSelection");

        frame.add(mainPanel);
        frame.setVisible(true);

        showCard("CustomerInfo");
    }

    public void showCard(String name) {
        cardLayout.show(mainPanel, name);
    }

    public JFrame getFrame() {
        return frame;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PizzaOrderApp::new);
    }
}
