import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToppingPanel extends JPanel implements ItemListener {

    //Attributes
    private String[] toppingNames = {
        "Egg",
        "Cheese",
        "Tomato",
        "Onion",
        "Salad",
        "Cucumber",
        "BBQ Sauce",
        "Mayonnaise",
        "Mustard"
    };
    
    private double[] toppingPrices = {
        1.00, 1.50, 0.50, 0.30, 0.50, 0.50, 0.30, 0.30, 0.30
    };

    private JCheckBox[] toppings;
    private JLabel costLabel;

    //Constructor
    public ToppingPanel() {

        setLayout(new GridLayout(0,1,5,5));

        setBorder(BorderFactory.createTitledBorder("Toppings"));

        toppings = new JCheckBox[toppingNames.length];

        costLabel = new JLabel ("Toppings Cost: RM0.00");

        //Create checkboxes
        for (int i = 0; i < toppingNames.length; i++) {
            toppings[i] = new JCheckBox(String.format("%s (RM%.2f)", toppingNames[i], toppingPrices[i]));

            toppings[i].addItemListener(this);

            add(toppings[i]);
        }

        add(costLabel);
    }

    //Get selected topping names
    public String[] getSelectedToppings() {

        int count = 0;

        //Count selected toppings
        for(int i = 0; i < toppings.length; i++) {

            if(toppings[i].isSelected()) {
                count++;
            }
        }

        String[] selectedToppings = new String[count];
        
        int index = 0;

        //Store selected topping names
        for (int i = 0; i < toppings.length; i++) {
            if(toppings[i].isSelected()) {
                selectedToppings[index] = toppingNames[i];
                index++;
            }
        }
        return selectedToppings;

    }

    //Get total topping cost
    public double getToppingsCost() {
        return calculateToppingsCost();
    }

    //Calculate total topping cost
    public double calculateToppingsCost() {
        double total = 0; 

        for (int i = 0; i < toppings.length; i++) {
            if(toppings[i].isSelected()) {
                total += toppingPrices[i];
            }
        }
        return total;
    }

    //Reset all checkboxes
    public void reset() {
        for (int i = 0; i < toppings.length; i++) {
            toppings[i].setSelected(false);
        }
    }

    //Item event handling
    @Override
    public void itemStateChanged(ItemEvent e) {

        costLabel.setText(String.format("Toppings Cost: RM%.2f", calculateToppingsCost()));
    }
}
