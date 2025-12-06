import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/**
 * Programmer's Details:
 * Name: Domingo, Francis Zachary
 * Date Created: 30/01/2025
 * Problem Description: Personalized Pizza Ordering System
 	This program utilizes the Java Swing framework to create a pizza ordering form. 
 	The application will allows its users to choose and customize their own pizza order with
 	a selection of additional pizza toppings. By the end, the application should display and calculate the
 	final price with tax based on the chosen pizza toppings. 
 */

public class Pizza_2023100730 {

	// These values are fixed for the image dimensions of the pictures used in the program, base price of the pizza, and tax percentage used
    private static final int IMAGE_WIDTH = 80; 
    private static final int IMAGE_HEIGHT = 80; 
    private static final double BASE_PRICE = 100.00; 
    private static final double TAX_RATE = 0.20; 

    // The variables are used to store the pizza price and the decimal format for the numbers
    private static double pizzaPrice = BASE_PRICE; 
    private static DecimalFormat df = new DecimalFormat("###,###.00"); 

    // These are the labels that will display the price details on your screen
    private static JLabel lblPizzaPrice; 
    private static JLabel lblTax; 
    private static JLabel lblTotal; 

    // These buttons are for placing and clearing an order or selection
    private static JButton btnClear; 
    private static JButton btnOrder; 

    // The main function that runs the pizza ordering application
    public static void main(String[] args) {
    	// Create the main window or frame for the program 
        JFrame frmMain = new JFrame("Personalized Pizza Form");
        frmMain.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frmMain.setSize(500, 750); // Set the width and height of the frame
       
        // This set of codes defines the layout of the main frame
        frmMain.setLayout(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.insets = new Insets(5, 5, 5, 5); // This grid adds spaces between the columns

        // This section of code is for the title and logo of the pizza order form 
        JPanel pnlTitle = new JPanel(new GridBagLayout()); // Panel for the title of the pizza order form 
        gbc.anchor = GridBagConstraints.WEST;  
        JLabel lblTitleImage = new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/pizzaicon.png")); // Pizza Icon image for the logo of the pizza order form 
        lblTitleImage.setPreferredSize(new Dimension(IMAGE_WIDTH, IMAGE_HEIGHT)); // This sets the preferred size for image logo
        gbc.gridx = 0; // This positions the image on the first column
        gbc.gridy = 0; // This positions the image on the first row
        gbc.gridheight = 3; // This code spans into 3 rows 
        pnlTitle.add(lblTitleImage, gbc); // Adds the image logo the to title panel

        // Add the title text to the screen
        gbc.gridx = 1; 
        gbc.gridy = 0; 
        gbc.gridheight = 1;  
        gbc.anchor = GridBagConstraints.CENTER; // Align the anchor to the center 
        JLabel lblLine1 = new JLabel("-------------------------------------", SwingConstants.CENTER); // Top line design for the title 
        lblLine1.setFont(new Font("Arial", Font.BOLD, 18)); // Font style 
        lblLine1.setForeground(Color.RED); // Font color 
        pnlTitle.add(lblLine1, gbc); // Add to the title panel

        gbc.gridy = 1; // Move to the next row
        JLabel lblTitle = new JLabel("Zach's Personalized Pizza"); // Title of the order form 
        lblTitle.setFont(new Font("Comic Sans MS", Font.ITALIC, 20)); // Font style for the title
        lblTitle.setForeground(Color.RED);
        pnlTitle.add(lblTitle, gbc); // Add to the title panel 

        gbc.gridy = 2; // Move to the next row
        JLabel lblLine2 = new JLabel("-------------------------------------"); // Bottom line design for the title
        lblLine2.setFont(new Font("Arial", Font.BOLD, 18)); // Set font
        lblLine2.setForeground(Color.RED); // Set color
        pnlTitle.add(lblLine2, gbc); // Add to title panel

        gbc.gridy = 3; // Move to the next row
        JLabel lblOrderForm = new JLabel("Order Form", SwingConstants.RIGHT); // Order form label
        lblOrderForm.setFont(new Font("Comic Sans MS", Font.PLAIN, 20)); // Font style 
        lblOrderForm.setForeground(Color.GREEN); // Font color
        pnlTitle.add(lblOrderForm, gbc); // Add to title panel

        gbc.gridx = 0; // This resets the row position 
        gbc.gridy = 0; // This resets the column position 
        gbc.gridwidth = 2; // This spans the code into 2 columns 
        frmMain.add(pnlTitle, gbc); // Add title panel to frame

        // Section to display the basic pizza ingredients
        JPanel pnlIngredients = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); // Panel for the pizza ingredients
        pnlIngredients.add(new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/crust.png"))); // Regular Pizza Crust image
        pnlIngredients.add(new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/plus.png"))); // Plus image
        pnlIngredients.add(new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/cheese.png"))); // Cheese Topping image
        pnlIngredients.add(new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/plus.png"))); // Plus image
        pnlIngredients.add(new JLabel(resizeImage("C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/pizzasauce.png"))); // Pizza Sauce image

        gbc.gridy = 4; // Move to the next row
        frmMain.add(pnlIngredients, gbc); // Add the pizza ingredients panel to frame

        // Panel for selecting the pizza toppings
        JPanel pnlIngredientsText = new JPanel(new FlowLayout(FlowLayout.CENTER, 60, 0)); // Panel for the pizza ingredient names
        pnlIngredientsText.add(new JLabel("Regular Pizza Crust")); // Label for regular pizza crust
        pnlIngredientsText.add(new JLabel("Cheese")); // Label for cheese topping
        pnlIngredientsText.add(new JLabel("Pizza Sauce")); // Label for pizza sauce

        gbc.gridy = 5; // Move to the next row
        frmMain.add(pnlIngredientsText, gbc); // Adds the pizza ingredients to the text panel to frame

        // Line Separator Label 
        JLabel lblSeparator1 = new JLabel("-----------------------------------------------------------------------------------------------------------", SwingConstants.CENTER); // This line is used a separator
        gbc.gridy = 6; // Move to the next row
        frmMain.add(lblSeparator1, gbc); // Add separator to the frame

        // Pizza Toppings Panel
        JLabel lblToppings = new JLabel("Toppings Choices", SwingConstants.LEFT); // Pizza toppings of choice label
        lblToppings.setFont(new Font("Helvetica", Font.BOLD, 17));
        lblToppings.setForeground(Color.magenta);

        gbc.gridy = 7; // Move to the next row
        frmMain.add(lblToppings, gbc); // Add pizza toppings label to frame

        JPanel pnlToppings = new JPanel(new GridLayout(2, 5, 3, 3)); // Panel for pizza toppings
        String[] toppings = { "Pepperoni", "Extra Cheese", "       Ham", "Pineapple", "Onion", "Bacon", "Sausage", "Olives", "Peppers", "Mushroom" }; // Pizza topping names and choices
        int[] prices = { 7500, 5500, 6500, 2500, 1500, 3000, 2000, 3000, 2500, 2500 }; // Pizza topping prices
        String[] images = {
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/pepperoni.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/extracheese.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/ham.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/pineapple.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/onion.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/bacon.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/sausage.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/olives.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images/peppers.png",
            "C:/Users/zachd/eclipse-workspace/Pizza_2023100730/images//mushroom.png",
        };

        // Creates a pizza topping selection with designated checkboxes to choose from 
        ArrayList<JCheckBox> chkToppingCheckBoxes = new ArrayList<>(); // An array list to hold all the pizza topping checkboxes

        for (int i = 0; i < toppings.length; i++) {
            final int index = i; // This code captures the current index that will be by the action listener
            JPanel pnlToppingItem = new JPanel(); // The panel for each pizza topping item
            pnlToppingItem.setLayout(new BoxLayout(pnlToppingItem, BoxLayout.Y_AXIS)); // The box layout will layout the pizza topping items vertically

            JLabel lblToppingImage = new JLabel(resizeImage(images[i])); // The image that will be used for the pizza toppings
            JLabel lblToppingName = new JLabel(toppings[i], SwingConstants.CENTER); // This code holds each name for pizza toppings. 
            JCheckBox chkToppingCheckbox = new JCheckBox(" P " + df.format(prices[i] / 100.0)); // The checkbox for pizza topping with a fixed price
            chkToppingCheckbox.setForeground(Color.BLUE); // This sets the checkbox text color

            // When a pizza topping is selected, this updates the current price
            chkToppingCheckbox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    updatePrice(prices[index], chkToppingCheckbox.isSelected(), lblPizzaPrice, lblTax, lblTotal); // This code updates the price based on selection
                    btnClear.setEnabled(isAnyToppingSelected(chkToppingCheckBoxes)); // This either enables or disables a clear button based on the selection
                }
            });

            chkToppingCheckBoxes.add(chkToppingCheckbox); // This adds a checkbox to the array list

            pnlToppingItem.setAlignmentX(Component.CENTER_ALIGNMENT); // This alignment centers the pizza topping items
            pnlToppingItem.add(lblToppingImage); // This adds the pizza topping images
            pnlToppingItem.add(lblToppingName); // This adds the pizza  topping names
            pnlToppingItem.add(chkToppingCheckbox); // This adds the pizza topping checkboxes 
            pnlToppings.add(pnlToppingItem); //This adds the pizza topping item to pizza toppings panel
        }

        gbc.gridy = 8; // Move to the next row
        frmMain.add(pnlToppings, gbc); // Add the pizza toppings panel to the main frame

        // These buttons are used to place an order or reset selections
        JPanel pnlButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5)); // The panel layout for the buttons 
        btnOrder = new JButton("Order Now"); // The button to place order
        btnClear = new JButton("Clear"); // The button to clear selections
        btnClear.setEnabled(false); // The button is initially set to be disabled

        // This action listener waits for the Order Now button to be pressed 
        btnOrder.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // This checks if any pizza toppings have been selected
                if (isAnyToppingSelected(chkToppingCheckBoxes)) {
                    // This calculates the total with the tax 
                    double tax = pizzaPrice * TAX_RATE; // This calculates tax and its rate 
                    lblTax.setText("Tax (20%): Php: " + df.format(tax)); // This updates the tax label
                    lblTotal.setText("Total Price: Php: " + df.format(pizzaPrice + tax)); // This updates the total price label

                    // Allows the tax and total labels to be visible
                    lblTax.setVisible(true);
                    lblTotal.setVisible(true);
                } else {
                    // If no toppings are selected, just calculate the total based on the base price
                    double tax = BASE_PRICE * TAX_RATE; // Calculate tax based on base price
                    lblTax.setText("Tax (20%): Php: " + df.format(tax)); // Update the tax label
                    lblTotal.setText("Total Price: Php: " + df.format(BASE_PRICE + tax)); // Update the total price label

                    // Allows the tax and total labels to be visible
                    lblTax.setVisible(true);
                    lblTotal.setVisible(true);
                }

                // Disable only the order now button
                btnOrder.setEnabled(false);
                // Enable the clear button
                btnClear.setEnabled(true);
            }
        });


     // This action listener is for the Clear button, once the action listener is triggered it resets all pizza topping selections 
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // This unselects all the pizza topping checkboxes
                for (JCheckBox checkBox : chkToppingCheckBoxes) {
                    checkBox.setSelected(false);
                }

                // This resets the pizza pricing to the base pricing
                pizzaPrice = BASE_PRICE;

                // This resets the price labels
                updatePrice(0, false, lblPizzaPrice, lblTax, lblTotal);

                // This hides the tax and the total values but keeps the labels visible to the user that is ordering 
                lblTax.setText("Tax (20%): Php: "); // This resets the tax label to blank
                lblTotal.setText("Total Price: Php: "); // This resets the total label to blank

                // This disables the clear button after resetting
                btnClear.setEnabled(false);

                // This re-enables the order now button after clearing is done 
                btnOrder.setEnabled(true);
            }
        });

        pnlButtonPanel.add(btnOrder); // Adds the order now button to panel
        pnlButtonPanel.add(btnClear); // Adds the clear button to panel

        gbc.gridy = 9; // Move to the next row
        frmMain.add(pnlButtonPanel, gbc); // This adds the button panel to the main frame

        // This is the second separator line 
        JLabel lblSeparator2 = new JLabel("-----------------------------------------------------------------------------------------------------------", SwingConstants.CENTER); // The second separator line
        gbc.gridy = 10; 
        frmMain.add(lblSeparator2, gbc);

        // This code contains the pizza order details panel 
        JPanel pnlOrderDetails = new JPanel(new GridLayout(3, 1)); // The panel for the pizza order details

        lblPizzaPrice = new JLabel("Pizza Price: Php " + df.format(pizzaPrice), SwingConstants.LEFT); // The label for the pizza price
        lblTax = new JLabel("Tax (20%): ", SwingConstants.LEFT); // The label for the tax amount
        lblTotal = new JLabel("Total Price:  " , SwingConstants.LEFT); // The label for the total price
        

        pnlOrderDetails.add(lblPizzaPrice); // This adds the pizza price label to the panel
        pnlOrderDetails.add(lblTax); // This adds the tax label to the panel
        pnlOrderDetails.add(lblTotal); // This adds the total price label to the panel

        gbc.gridy = 11; // Move to the next row
        frmMain.add(pnlOrderDetails, gbc); // This adds the order details panel to the frame
        
        
        frmMain.setVisible(true); // This allows the frame to be displayed 
    }

    // This updates the pizza price based on selected pizza toppings.
    private static void updatePrice(int toppingPrice, boolean isSelected, JLabel lblPizzaPrice, JLabel lblTax, JLabel lblTotal) {
        if (isSelected) {
            pizzaPrice += toppingPrice / 100.0; // This adds the price if selected
        } else {
            pizzaPrice -= toppingPrice / 100.0; // This subtracts the price if reselected 
        }

        // This updates the labels
        lblPizzaPrice.setText("Pizza Price: Php " + df.format(pizzaPrice)); // Updates the pizza pricing label
        double tax = pizzaPrice * TAX_RATE; // This calculates the tax
        lblTax.setText("Tax (20%): Php " + df.format(tax)); // This updates the tax label
        lblTotal.setText("Total Price: Php " + df.format(pizzaPrice + tax)); // Updates the total pricing label
    }

    // Checks if any pizza topping is selected.
    private static boolean isAnyToppingSelected(ArrayList<JCheckBox> chkToppingCheckBoxes) {
        for (JCheckBox checkBox : chkToppingCheckBoxes) {
            if (checkBox.isSelected()) {
                return true; // This returns the value if it is true, this code runs when the checkbox is selected
            }
        }
        return false; // This returns false if there are no checkboxes that have been selected
    }

    // Resizes an image to fit the specified dimensions that are needed for the order form 
    private static ImageIcon resizeImage(String imagePath) {
        ImageIcon imageIcon = new ImageIcon(imagePath); // This create the ImageIcon from the path
        Image image = imageIcon.getImage(); // This gets the image source 
        Image newImage = image.getScaledInstance(IMAGE_WIDTH, IMAGE_HEIGHT, Image.SCALE_SMOOTH); // This resizes the image
        return new ImageIcon(newImage); // This returns the resized image 
    }
}