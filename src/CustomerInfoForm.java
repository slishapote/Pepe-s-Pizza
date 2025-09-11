import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomerInfoForm {
    private JTextField nameTextField;
    private JTextField addressTextField;
    private JTextField phoneTextField;
    private JButton startOrderButton;
    private JPanel mainPanel;
    private JLabel titleLabel;


     public CustomerInfoForm() {
            startOrderButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Validate inputs
                    if (nameTextField.getText().isEmpty() ||
                            addressTextField.getText().isEmpty() ||
                            phoneTextField.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(null,
                                "Please fill all fields before proceeding.");
                        return;
                    }

                    // Open pizza selection form
                    JFrame pizzaFrame = new JFrame("Pizza Selection");
                    pizzaFrame.setContentPane(new PizzaSelectionForm(
                            nameTextField.getText(),
                            addressTextField.getText(),
                            phoneTextField.getText()).getMainPanel());
                    pizzaFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    pizzaFrame.pack();
                    pizzaFrame.setVisible(true);

                    // Close current window
                    JFrame currentFrame = (JFrame) SwingUtilities.getWindowAncestor(mainPanel);
                    currentFrame.dispose();
                }
            });
        }

        public JPanel getMainPanel() {
            return mainPanel;
        }

        public static void main(String[] args) {
            JFrame frame = new JFrame("Pizza Order System");
            frame.setContentPane(new CustomerInfoForm().getMainPanel());
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();

            frame.setMinimumSize(new Dimension(400,300));
            frame.setVisible(true);
        }
}

