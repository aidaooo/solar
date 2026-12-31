import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RoleSelectionGUI extends JFrame implements ActionListener {
    
    //Attributes
    private SystemData data;
    private JComboBox<String> roleBox;
    private JButton continueButton;
    private JButton exitButton;
    
    //Constructor
    public RoleSelectionGUI(SystemData data) {
        this.data = data;
        
        //Frame settings
        setTitle("Solar Burger Ordering System");
        setSize(420,250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout(10,10));

        //Title
        JLabel titleLabel = new JLabel("SOLAR BURGER", JLabel.CENTER);

        titleLabel.setFont(new Font("Arial", Font.BOLD, 25));
        add(titleLabel,BorderLayout.NORTH);

        //Role selection panel
        JPanel rolePanel = new JPanel(new FlowLayout());
        JLabel roleLabel = new JLabel("User Role: ");
        String[] roles = {"Customer", "Seller"};

        roleBox = new JComboBox<String>(roles);

        rolePanel.add(roleLabel);
        rolePanel.add(roleBox);

        add(rolePanel, BorderLayout.CENTER);

        //Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        continueButton = new JButton("Continue");
        exitButton = new JButton("Exit");

        //Register action listeners
        continueButton.addActionListener(this);
        exitButton.addActionListener(this);

        buttonPanel.add(continueButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // select user role
    public void selectRole() {
        String selectedRole = (String) roleBox.getSelectedItem();

        User user;

        if ("Customer".equals(selectedRole)) {
            user= new Customer(data);
        } else {
            user = new Seller(data);
        }

        // runtime polymorphism 
        user.performAction();

        // temp confirmation for testing 
        JOptionPane.showMessageDialog(
            this, selectedRole + " role selected. ", "Role Selection", JOptionPane.INFORMATION_MESSAGE
        );
    }

    // event handling
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == continueButton) {
            selectRole();
        } else if (e.getSource() == exitButton) {
            int choice = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    // main method 
    public static void main(String [] args) {
        SystemData data = new SystemData();

        RoleSelectionGUI gui = new RoleSelectionGUI(data);
        
        gui.setVisible(true);
    }
}


