import javax.swing.*;

public class CustomerInfoPanel {
    private JPanel panel;
    private JTextField nameField;
    private JTextField addressField;
    private JTextField phoneField;
    private JButton startOrderButton;

    public CustomerInfoPanel(PizzaOrderApp app) {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Enter Customer Info:"));

        nameField = new JTextField(10);
        addressField = new JTextField(10);
        phoneField = new JTextField(10);

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Address:"));
        panel.add(addressField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        startOrderButton = new JButton("Start Order");
        panel.add(startOrderButton);

        // Action: go to pizza selection panel
        startOrderButton.addActionListener(e -> {
            if (nameField.getText().isEmpty() || addressField.getText().isEmpty() || phoneField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please fill in all fields!");
            } else {
                app.showCard("PizzaSelection");
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }
}

