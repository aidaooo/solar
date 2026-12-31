import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class BurgerPanel extends JPanel implements ItemListener {
    
    // attributes
    private ArrayList<MenuItem> menuItems;
    private JComboBox<String> burgerBox;
    private JLabel priceLabel;

    //constructor
    public BurgerPanel(ArrayList<MenuItem> menuItems) {
        this.menuItems = menuItems;

        setLayout(new GridLayout(0, 1, 5, 5));

        setBorder(BorderFactory.createTitledBorder("Burger"));
        burgerBox = new JComboBox<String>();

        // get burger name from menu
        for (int i = 0; i < menuItems.size(); i++) {
            burgerBox.addItem(menuItems.get(i).getItemName());

        }

        // price label
        priceLabel = new JLabel();

        if (menuItems.isEmpty()) {
            priceLabel.setText("No burgers available.");
        }
        else {
            priceLabel.setText(String.format("Price: RM%.2f", getBurgerPrice()));

        }

        // register item listener
        burgerBox.addItemListener(this);

        add(new JLabel("Select Burger:"));
        add(burgerBox);
        add(priceLabel);
    }

    // get selected burger name
    public String getSelectedBurgerName() {
        int index = burgerBox.getSelectedIndex();

        if (index == -1) {
            return "";
        }
        return menuItems.get(index).getItemName();
    }

    // get selected burger price
    public double getBurgerPrice(){
        int index = burgerBox.getSelectedIndex();

        if (index == -1) {
            return 0.00;
        }
        return menuItems.get(index).getPrice();
    }

    // reset selection
    public void reset() {
        if (burgerBox.getItemCount() > 0) {
            burgerBox.setSelectedIndex(0);
        }
    }

    //item event handling
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            priceLabel.setText(
                String.format("Price: RM%.2f", getBurgerPrice())
            );
        }
    }
}
