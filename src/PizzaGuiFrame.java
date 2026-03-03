import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.*;

public class PizzaGuiFrame extends JFrame {

    private JRadioButton thinCrust, regularCrust, deepDishCrust;
    private ButtonGroup crustGroup;

    private JComboBox<String> sizeCombo;

    private JCheckBox topping1, topping2, topping3, topping4, topping5, topping6, topping7;

    private JTextArea orderTextArea;

    private JButton orderBtn, clearBtn, quitBtn;

    private final double[] sizePrices = {8.00, 12.00, 16.00, 20.00};
    private final String[] sizeNames = {"Small", "Medium", "Large", "Super"};
    private final double TOPPING_COST = 1.00;
    private final double TAX_RATE = 0.07;

    public PizzaGuiFrame() {
        setTitle("Pizza Order System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        topPanel.add(buildCrustPanel());
        topPanel.add(buildSizePanel());
        topPanel.add(buildToppingsPanel());

        JPanel receiptPanel = buildReceiptPanel();

        JPanel buttonPanel = buildButtonPanel();

        add(topPanel, BorderLayout.NORTH);
        add(receiptPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setMinimumSize(new Dimension(600, 550));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel buildCrustPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Crust Type",
                TitledBorder.CENTER, TitledBorder.TOP));

        thinCrust = new JRadioButton("Thin");
        regularCrust = new JRadioButton("Regular", true);
        deepDishCrust = new JRadioButton("Deep-dish");

        crustGroup = new ButtonGroup();
        crustGroup.add(thinCrust);
        crustGroup.add(regularCrust);
        crustGroup.add(deepDishCrust);

        panel.add(thinCrust);
        panel.add(regularCrust);
        panel.add(deepDishCrust);

        return panel;
    }

    private JPanel buildSizePanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Pizza Size",
                TitledBorder.CENTER, TitledBorder.TOP));

        sizeCombo = new JComboBox<>(new String[]{
                "Small  - $8.00",
                "Medium - $12.00",
                "Large  - $16.00",
                "Super  - $20.00"
        });
        sizeCombo.setFont(new Font("Monospaced", Font.PLAIN, 13));
        panel.add(sizeCombo);

        return panel;
    }

    private JPanel buildToppingsPanel() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 3, 3));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Toppings  (+$1.00 each)",
                TitledBorder.CENTER, TitledBorder.TOP));

        topping1 = new JCheckBox("🧄 Garlic Tentacles");
        topping2 = new JCheckBox("🧀 Monster Cheese Blob");
        topping3 = new JCheckBox("🍄 Mutant Mushrooms");
        topping4 = new JCheckBox("🫑 Swamp Peppers");
        topping5 = new JCheckBox("🥩 Dragon Meat");
        topping6 = new JCheckBox("🐙 Squid Ink Olives");
        topping7 = new JCheckBox("🌶️ Lava Jalapeños");

        panel.add(topping1);
        panel.add(topping2);
        panel.add(topping3);
        panel.add(topping4);
        panel.add(topping5);
        panel.add(topping6);
        panel.add(topping7);

        return panel;
    }

    private JPanel buildReceiptPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Order Receipt",
                TitledBorder.CENTER, TitledBorder.TOP));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 10, 5, 10),
                BorderFactory.createTitledBorder(
                        BorderFactory.createEtchedBorder(), "Order Receipt",
                        TitledBorder.CENTER, TitledBorder.TOP)));

        orderTextArea = new JTextArea(10, 50);
        orderTextArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        orderTextArea.setEditable(false);
        orderTextArea.setBackground(new Color(255, 255, 240));

        JScrollPane scrollPane = new JScrollPane(orderTextArea);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        orderBtn = new JButton("  Order  ");
        clearBtn = new JButton("  Clear  ");
        quitBtn  = new JButton("  Quit   ");

        orderBtn.setBackground(new Color(60, 179, 113));
        orderBtn.setForeground(Color.WHITE);
        clearBtn.setBackground(new Color(70, 130, 180));
        clearBtn.setForeground(Color.WHITE);
        quitBtn.setBackground(new Color(205, 92, 92));
        quitBtn.setForeground(Color.WHITE);

        Font btnFont = new Font("SansSerif", Font.BOLD, 14);
        orderBtn.setFont(btnFont);
        clearBtn.setFont(btnFont);
        quitBtn.setFont(btnFont);

        orderBtn.addActionListener(e -> buildOrder());
        clearBtn.addActionListener(e -> clearForm());
        quitBtn.addActionListener(e -> quitApp());

        panel.add(orderBtn);
        panel.add(clearBtn);
        panel.add(quitBtn);

        return panel;
    }

    private void buildOrder() {

        String crust = "";
        if (thinCrust.isSelected()) crust = "Thin";
        else if (regularCrust.isSelected()) crust = "Regular";
        else if (deepDishCrust.isSelected()) crust = "Deep-dish";

        if (crust.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a crust type.", "Missing Crust", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int sizeIndex = sizeCombo.getSelectedIndex();
        String sizeName = sizeNames[sizeIndex];
        double basePrice = sizePrices[sizeIndex];


        JCheckBox[] toppings = {topping1, topping2, topping3, topping4, topping5, topping6, topping7};
        StringBuilder toppingList = new StringBuilder();
        int toppingCount = 0;
        for (JCheckBox t : toppings) {
            if (t.isSelected()) {
                toppingList.append(String.format("  %-35s $%5.2f%n",
                        t.getText().replaceAll("[^\\x00-\\x7F]", "").trim(), TOPPING_COST));
                toppingCount++;
            }
        }

        if (toppingCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one topping.", "Missing Toppings", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double toppingTotal = toppingCount * TOPPING_COST;
        double subTotal = basePrice + toppingTotal;
        double tax = subTotal * TAX_RATE;
        double total = subTotal + tax;

        StringBuilder receipt = new StringBuilder();
        String divider  = "=========================================\n";
        String line     = "-----------------------------------------\n";

        receipt.append(divider);
        receipt.append(String.format("  %-35s %s%n", "Type of Crust & Size", "Price"));
        receipt.append(String.format("  %-35s $%5.2f%n", crust + " / " + sizeName, basePrice));
        receipt.append(line);
        receipt.append(String.format("  %-35s %s%n", "Ingredient", "Price"));
        receipt.append(toppingList);
        receipt.append(line);
        receipt.append(String.format("  %-35s $%5.2f%n", "Sub-total:", subTotal));
        receipt.append(String.format("  %-35s $%5.2f%n", "Tax (7%):", tax));
        receipt.append(line);
        receipt.append(String.format("  %-35s $%5.2f%n", "Total:", total));
        receipt.append(divider);

        orderTextArea.setText(receipt.toString());
    }

    private void clearForm() {
        crustGroup.clearSelection();
        regularCrust.setSelected(true);
        sizeCombo.setSelectedIndex(0);
        JCheckBox[] toppings = {topping1, topping2, topping3, topping4, topping5, topping6, topping7};
        for (JCheckBox t : toppings) t.setSelected(false);
        orderTextArea.setText("");
    }

    private void quitApp() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit?",
                "Confirm Quit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}