import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddOnPanel extends JPanel implements ItemListener {

    // attributes
    private String[] addOnNames = {
            "None",
            "Fries",
            "Coke",
            "Mineral Water",
            "Fries + Coke",
            "Fries + Mineral Water"
    };

    private double[] addOnPrices = {
            0.00, 4.00, 2.50, 1.50, 6.00, 5.00
        };

    private JRadioButton[] addOns;
    private ButtonGroup addOnGroup;
    private JLabel costLabel;

    // constructor
    public AddOnPanel() {
        setLayout(new GridLayout(0, 1, 5, 5));

        setBorder(BorderFactory.createTitledBorder("Add-ons"));

        addOns = new JRadioButton[addOnNames.length];

        addOnGroup = new ButtonGroup();

        costLabel = new JLabel("Add-on Cost: RM0.00");

        // create radio buttons
        for (int i = 0; i < addOnNames.length; i++) {
            addOns[i] = new JRadioButton(
                    String.format(
                            "%s (RM%.2f)",
                            addOnNames[i],
                            addOnPrices[i]));

            addOnGroup.add(addOns[i]);

            addOns[i].addItemListener(this);

            add(addOns[i]);
        }

        // default selection
        addOns[0].setSelected(true);

        add(costLabel);
    }

    // get selected add on names
    public String getSelectedAddOn() {
        for (int i = 0; i < addOns.length; i++) {
            if (addOns[i].isSelected()) {
                return addOnNames[i];
            }
        }
        return "None";
    }

    // get selected add-on cost
    public double getAddOnCost() {
        for (int i = 0; i < addOns.length; i++) {
            if (addOns[i].isSelected()) {
                return addOnPrices[i];
            }
        }
        return 0.00;
    }

    // reset selection
    public void reset() {
        addOns[0].setSelected(true);
    }

    // item event handling
    @Override
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            costLabel.setText(
                    String.format(
                            "Add-on Cost: RM%.2f",
                            getAddOnCost()));
        }
    }
}