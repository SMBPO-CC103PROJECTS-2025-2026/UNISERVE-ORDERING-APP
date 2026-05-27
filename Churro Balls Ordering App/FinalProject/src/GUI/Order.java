package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URISyntaxException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import DataManager.DataManager;
import Helper.FileLoader;
import Helper.ImageLoader;
import Helper.Transaction;

public class Order extends JPanel {

    public Order(Window window)
    {
        this.window=window;
        this.dm=DataManager.getInstance();
        this.valueLarge=0;
        this.valueSmall=0;
        setBackground(BACKGROUND);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        setAlignmentX(CENTER_ALIGNMENT);

        btnAddSmall=new JButton("+");
        btnMinusSmall=new JButton("-");
        quantityLabelSmall=new JLabel("Quantity: ");
        counterLabelSmall=new JLabel(String.valueOf(valueSmall));

        btnAddLarge=new JButton("+");
        btnMinusLarge=new JButton("-");
        quantityLabelLarge=new JLabel("Quantity: ");
        counterLabelLarge=new JLabel(String.valueOf(valueLarge));

        toppingLabelSmall=new JLabel("Toppings: ");
        toppingsSmall=new JComboBox<String>();
        loadToppingsSmall(toppingsSmall);

        toppingLabelLarge=new JLabel("Toppings: ");
        toppingsLarge=new JComboBox<String>();
        loadToppingsLarge(toppingsLarge);

        drizzleLabelSmall=new JLabel("Drizzle: ");
        drizzleSmall=new JComboBox<String>();
        loadDrizzleSmall(drizzleSmall);

        drizzleLabelLarge=new JLabel("Drizzle: ");
        drizzleLarge=new JComboBox<String>();
        loadDrizzleLarge(drizzleLarge);

        smallLabel=new JLabel("Small Churro Balls (PHP 10.00)");
        btnAddSmall.addActionListener(e->addValue(counterLabelSmall,smallLabel));
        btnMinusSmall.addActionListener(e->minusValue(counterLabelSmall,smallLabel));

        largeLabel=new JLabel("Large Churro Balls (PHP 20.00)");
        btnAddLarge.addActionListener(e->addValue(counterLabelLarge,largeLabel));
        btnMinusLarge.addActionListener(e->minusValue(counterLabelLarge,largeLabel));

        menu=new JMenu("Menu");

        totalLabel=new JLabel("0.00");
        orderBtn=new JButton("Order");
        orderBtn.addActionListener(e->orderHandler());

        instructionsArea = new JTextArea(); 

        add(menuField(menu));
        add(fieldLogo());
        add(separate());
        add(selection(countRowField(btnAddLarge, btnMinusLarge, counterLabelLarge, quantityLabelLarge), toppingsRowField(toppingLabelLarge, toppingsLarge), drizzleRowField(drizzleLabelLarge, drizzleLarge),largeLabel));
        add(separate());
        add(selection(countRowField(btnAddSmall, btnMinusSmall, counterLabelSmall, quantityLabelSmall), toppingsRowField(toppingLabelSmall, toppingsSmall), drizzleRowField(drizzleLabelSmall, drizzleSmall), smallLabel));
        add(separate());
        add(instructionsField(instructionsArea));
        add(separate());
        add(separate());
        add(showTotal(totalLabel));
        add(separate());
        add(fieldBtn(orderBtn));
        
        checkAllField();
    }

    private JPanel menuField(JMenu menu)
    {
        JPanel panel = new JPanel(new BorderLayout());  // BorderLayout for left/right
        panel.setBackground(BACKGROUND);
        
        // LEFT SIDE - Menu
        JMenuBar bar = new JMenuBar();
        bar.setBackground(BACKGROUND);
        menu.setBackground(BACKGROUND);
        menu.setFont(TEXTTITLE);
        menu.setForeground(TEXT);
        menu.setFocusPainted(false);
        bar.add(menu);
        
        // RIGHT SIDE - Track order button
        JButton trackBtn = new JButton("Track Order");
        trackBtn.setBackground(BACKGROUND);
        trackBtn.setBorder(BorderFactory.createLineBorder(BTN_HEADERS, 2, true));
        trackBtn.setFont(TEXTBTN);
        trackBtn.setForeground(TEXT);
        trackBtn.addActionListener(e -> trackOrder());
        trackBtn.setFocusPainted(false);
        
        trackBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                trackBtn.setBackground(BTN_HEADERS);
                trackBtn.setForeground(Color.WHITE);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                trackBtn.setBackground(BACKGROUND);
                trackBtn.setForeground(TEXT);
            }
        });
        
        panel.add(bar, BorderLayout.WEST);      // Menu on LEFT
        panel.add(trackBtn, BorderLayout.EAST); // Track order on RIGHT
        
        return panel;
    }

    private JPanel fieldBtn(JButton btn)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,80));
        panel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

        btn.setBackground(BACKGROUND);
        btn.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        btn.setFont(TEXTBTN);
        btn.setMaximumSize(BTNORDERSIZE);
        btn.setForeground(TEXT);
        btn.setAlignmentX(CENTER_ALIGNMENT);
        btn.addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                if(allFilled){return;}
                btn.setBackground(BTN_HEADERS);
                btn.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                if(allFilled){return;}
                btn.setBackground(BACKGROUND);
                btn.setForeground(TEXT);
            }
        });

        panel.add(btn);
        return panel;
    }

    private void orderHandler()
    {
        String smallQnty=counterLabelSmall.getText(),largeQnty=counterLabelLarge.getText();
        String smallChurro="Small Size Churro",largeChurro="Large Size churro";
        String instructionsInfo=instructionsArea.getText();
        String total=totalLabel.getText();
        String toppinglarge=(String)toppingsLarge.getSelectedItem(),toppingsmall=(String)toppingsSmall.getSelectedItem();
        String drizzlesmall=(String)drizzleSmall.getSelectedItem(),drizzlelarge=(String)drizzleLarge.getSelectedItem();
        if(total.equals("0.00")||toppinglarge.equals("Select Toppings")||toppingsmall.equals("Select Toppings")||drizzlesmall.equals("Select Drizzles")||drizzlelarge.equals("Select Drizzles"))
        {
            JOptionPane.showMessageDialog(this, "Please fill all fields","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Generate order ID and save to file
        String orderId = "ORD" + System.currentTimeMillis();
        String currentDate = window.getCurrentDateTime();
        String customerName = window.getCurrentUserName();
        
        saveOrderToFile(orderId, customerName, currentDate, smallQnty, largeQnty, 
                        toppinglarge, toppingsmall, drizzlelarge, drizzlesmall, 
                        instructionsInfo, total);
        
        // Simple confirmation message 
        JOptionPane.showMessageDialog(this, 
            "ORDER CONFIRMED!\n\nOrder ID: " + orderId + "\nTotal: PHP " + total + 
            "\n\nPlease save your Order ID to track your order.\n\nThank you for buying!", 
            "Order Success", JOptionPane.INFORMATION_MESSAGE);

        dm.takeOrder(smallChurro, largeChurro, smallQnty, largeQnty, total, instructionsInfo, toppinglarge, toppingsmall, drizzlelarge, drizzlesmall);
        
        orderBtn.setText("Logout");
        orderBtn.setBackground(new Color(255, 140, 0));
        orderBtn.setForeground(Color.WHITE);
        orderBtn.removeActionListener(orderBtn.getActionListeners()[0]);
        orderBtn.addActionListener(e -> toLanding());
    }
    
    private void saveOrderToFile(String orderId, String customerName, String date, 
                                  String smallQnty, String largeQnty, String toppingsmall, String toppinglarge, 
                                  String drizzlesmall, String drizzlelarge, 
                                  String instructions, String total)
    {
        try {
            File ordersDir = new File("orders");
            if (!ordersDir.exists()) {
                ordersDir.mkdir();
            }
            
            try (PrintWriter writer = new PrintWriter(new FileWriter("orders/" + orderId + ".txt"))) {
                writer.println("ORDER ID: " + orderId);
                writer.println("CUSTOMER: " + customerName);
                writer.println("DATE: " + date);
                writer.println("STATUS: PROCESSING");
                writer.println("============================");
                writer.println("Small Churro: " + smallQnty + " pc(s)");
                writer.println("Large Churro: " + largeQnty + " pc(s)");
                writer.println("Small Topping: " + toppingsmall);
                writer.println("Large Topping: " + toppinglarge);
                writer.println("Small Drizzle: " + drizzlesmall);
                writer.println("Large Drizzle: " + drizzlelarge);
                writer.println("Instructions: " + instructions);
                writer.println("TOTAL: PHP " + total);
                writer.println("============================");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void trackOrder()
    {
        JDialog trackDialog = new JDialog(window, "Track Order", true);
        trackDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        trackDialog.setLayout(new BorderLayout());
        trackDialog.getContentPane().setBackground(BACKGROUND);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Input field for order ID
        JLabel instructionLabel = new JLabel("Enter your Order ID:");
        instructionLabel.setFont(TEXTLABEL);
        instructionLabel.setForeground(TEXT);
        instructionLabel.setAlignmentX(CENTER_ALIGNMENT);
        
        JTextField orderIdField = new JTextField(15);
        orderIdField.setFont(TEXTINPUT);
        orderIdField.setForeground(TEXT);
        orderIdField.setBackground(Color.WHITE);
        orderIdField.setBorder(BorderFactory.createLineBorder(BTN_HEADERS, 2, true));
        orderIdField.setMaximumSize(new Dimension(300, 40));
        orderIdField.setAlignmentX(CENTER_ALIGNMENT);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.setBackground(BACKGROUND);
        
        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(BACKGROUND);
        searchBtn.setBorder(BorderFactory.createLineBorder(BTN_HEADERS, 2, true));
        searchBtn.setFont(TEXTBTN);
        searchBtn.setForeground(TEXT);
        searchBtn.setFocusPainted(false);
        
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(BACKGROUND);
        cancelBtn.setBorder(BorderFactory.createLineBorder(BTN_HEADERS, 2, true));
        cancelBtn.setFont(TEXTBTN);
        cancelBtn.setForeground(TEXT);
        cancelBtn.setFocusPainted(false);
        
        buttonPanel.add(searchBtn);
        buttonPanel.add(cancelBtn);
        
        mainPanel.add(instructionLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(orderIdField);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buttonPanel);
        
        trackDialog.add(mainPanel, BorderLayout.CENTER);
        trackDialog.pack();
        
        // CENTRALIZE THE DIALOG 
        trackDialog.setLocationRelativeTo(null);
        
        // Search button action
        searchBtn.addActionListener(e -> {
            String orderId = orderIdField.getText().trim();
            if (orderId.isEmpty()) {
                JOptionPane.showMessageDialog(trackDialog, "Please enter an Order ID", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            File orderFile = new File("orders/" + orderId + ".txt");
            if (!orderFile.exists()) {
                JOptionPane.showMessageDialog(trackDialog, "Order ID not found", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try (BufferedReader reader = new BufferedReader(new FileReader(orderFile))) {
                StringBuilder content = new StringBuilder();
                String line;
                String status = "";
                
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                    if (line.startsWith("STATUS: ")) {
                        status = line.substring(8);
                    }
                }
                
                String statusEmoji = "";
                switch(status) {
                    case "PROCESSING": statusEmoji = "🟡"; break;
                    case "COOKING": statusEmoji = "🍳"; break;
                    case "PACKAGING": statusEmoji = "📦"; break;
                    case "READY FOR PICKUP": statusEmoji = "✅"; break;
                    case "COMPLETED": statusEmoji = "🎉"; break;
                    case "CANCELLED": statusEmoji = "❌"; break;
                    default: statusEmoji = "📋";
                }
                
                // Close the search dialog
                trackDialog.dispose();
                
                // Show results in a new centralized dialog
                JTextArea resultArea = new JTextArea(
                    "📋 ORDER STATUS\n\n" +
                    "Order ID: " + orderId + "\n" +
                    "Status: " + statusEmoji + " " + status + "\n\n" +
                    "Full Details:\n" + content.toString()
                );
                resultArea.setEditable(false);
                resultArea.setFont(TEXTINPUT);
                resultArea.setBackground(BACKGROUND);
                resultArea.setForeground(TEXT);
                resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                
                JScrollPane scrollPane = new JScrollPane(resultArea);
                scrollPane.setPreferredSize(new Dimension(250, 300));
                
                JOptionPane.showMessageDialog(window, scrollPane, "Order Status", JOptionPane.INFORMATION_MESSAGE);
                    
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(trackDialog, "Error reading order");
            }
        });
        
        cancelBtn.addActionListener(e -> trackDialog.dispose());
        
        orderIdField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    searchBtn.doClick();
                }
            }
        });
        
        trackDialog.setVisible(true);
    }

    private String receipt()
    {
        String largeQnty=counterLabelLarge.getText();
        String smallQnty=counterLabelSmall.getText();
        if(largeQnty.isEmpty()||smallQnty.isEmpty()){return "0";}
        return Transaction.calculateTotalAmount(Double.parseDouble(smallQnty), Double.parseDouble(largeQnty));
    }

    private JPanel showTotal(JLabel label)
    {
        JPanel panel=new JPanel(new FlowLayout(FlowLayout.LEFT,5,5));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,80));
        panel.setBackground(BACKGROUND);

        JLabel totalLabel=new JLabel("Total:     PHP");
        totalLabel.setFont(TEXTTITLE);
        totalLabel.setForeground(TEXT);
        totalLabel.setAlignmentX(LEFT_ALIGNMENT);

        label.setFont(TEXTLABEL);
        label.setForeground(TEXT);

        panel.add(totalLabel);
        panel.add(label);
        return panel;
    }

    private JPanel instructionsField(JTextArea area)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        panel.setBackground(BACKGROUND);

        JLabel label=new JLabel("Special Instructions");
        label.setFont(TEXTTITLE);
        label.setForeground(TEXT);
        label.setAlignmentX(CENTER_ALIGNMENT);

        area.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,1,true));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setRows(AREAROWS);
        area.setFont(TEXTINPUT);
        area.setForeground(TEXT);

        JScrollPane areaScroll = new JScrollPane(area);
        areaScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        areaScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        areaScroll.setMinimumSize(AREASIZE);
        areaScroll.setMaximumSize(AREASIZE);
        areaScroll.setAlignmentX(CENTER_ALIGNMENT);
        areaScroll.getViewport().setBackground(BACKGROUND);
        areaScroll.setBackground(BACKGROUND);
        areaScroll.setBorder(BorderFactory.createLineBorder(BTN_HEADERS, 2, true));

        panel.add(label);
        panel.add(areaScroll);

        return panel;
    }

    private JPanel selection(JPanel top,JPanel bottom,JPanel newRow, JLabel title)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,Integer.MAX_VALUE));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        panel.setBackground(BACKGROUND);
        title.setForeground(TEXT);
        title.setFont(TEXTLABEL);
        title.setAlignmentX(CENTER_ALIGNMENT);

        panel.add(title);
        panel.add(top);
        panel.add(bottom);
        panel.add(newRow);
        return panel;
    }

    private JPanel toppingsRowField(JLabel name,JComboBox<String> toppings)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.X_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,60));
        panel.setBackground(BACKGROUND);

        name.setFont(TEXTLABEL);
        name.setForeground(TEXT);

        toppings.setBackground(BACKGROUND);
        toppings.setForeground(TEXT);
        toppings.setMaximumSize(FIELDSIZE);
        toppings.setMaximumRowCount(5);
        toppings.setFont(TEXTINPUT);
        toppings.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));

        JPanel rightPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10));
        rightPanel.setBackground(BACKGROUND);
        rightPanel.add(toppings);

        panel.add(name);
        panel.add(Box.createHorizontalGlue());
        panel.add(rightPanel);

        return panel;
    }

    private JPanel drizzleRowField(JLabel name,JComboBox<String> toppings)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.X_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,60));
        panel.setBackground(BACKGROUND);

        name.setFont(TEXTLABEL);
        name.setForeground(TEXT);

        toppings.setBackground(BACKGROUND);
        toppings.setForeground(TEXT);
        toppings.setMaximumSize(FIELDSIZE);
        toppings.setMaximumRowCount(5);
        toppings.setFont(TEXTINPUT);
        toppings.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));

        JPanel rightPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10));
        rightPanel.setBackground(BACKGROUND);
        rightPanel.add(toppings);

        panel.add(name);
        panel.add(Box.createHorizontalGlue());
        panel.add(rightPanel);

        return panel;
    }

    private JPanel countRowField(JButton comp, JButton comp2, JLabel count, JLabel name)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE,80));

        JPanel leftPanel=new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(BACKGROUND);

        name.setFont(TEXTLABEL);
        name.setForeground(TEXT);
        leftPanel.add(name);

        JPanel rightPanel=new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10));
        rightPanel.setBackground(BACKGROUND);

        count.setFont(TEXTLABEL);
        count.setForeground(TEXT);

        comp.setPreferredSize(BTNSIZE);
        comp.setBackground(BACKGROUND);
        comp.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        comp.setFocusPainted(false);
        comp.setHorizontalAlignment(JButton.CENTER);
        comp.setVerticalAlignment(JButton.CENTER);
        comp.setFont(TEXTBTN);
        comp.setForeground(TEXT);
        comp.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                comp.setBackground(BTN_HEADERS);
                comp.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                comp.setBackground(BACKGROUND);
                comp.setForeground(TEXT);
            }
        });

        comp2.setPreferredSize(BTNSIZE);
        comp2.setBackground(BACKGROUND);
        comp2.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        comp2.setFocusPainted(false);
        comp2.setHorizontalAlignment(JButton.CENTER);
        comp2.setVerticalAlignment(JButton.CENTER);
        comp2.setFont(TEXTBTN);
        comp2.setForeground(TEXT);
        comp2.addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                comp2.setBackground(BTN_HEADERS);
                comp2.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                comp2.setBackground(BACKGROUND);
                comp2.setForeground(TEXT);
            }
        });

        rightPanel.add(comp2);
        rightPanel.add(count);
        rightPanel.add(comp);

        panel.add(leftPanel);
        panel.add(Box.createHorizontalGlue());
        panel.add(rightPanel);
        return panel;
    }

    private JPanel fieldLogo()
    {
        JLabel label=new JLabel(ImageLoader.loadUniLogo(WIDTHLOGO, HEIGHTLOGO));
        JPanel panelImage=new JPanel();
        panelImage.setLayout(new BoxLayout(panelImage,BoxLayout.Y_AXIS));
        panelImage.setBackground(BACKGROUND);
        label.setMaximumSize(LOGOSIZE);
        label.setBackground(BACKGROUND);
        label.setAlignmentX(CENTER_ALIGNMENT);
        panelImage.add(label);
        add(Box.createVerticalStrut(15));

        return panelImage;
    }

    private void addValue(JLabel labelCounter,JLabel label)
    {
        if(label.equals(largeLabel))
        {
            valueLarge++;
            labelCounter.setText(String.valueOf(valueLarge));
        }
        else if(label.equals(smallLabel))
        {
            valueSmall++;
            labelCounter.setText(String.valueOf(valueSmall));
        }
        totalLabel.setText(receipt());
    }

    private void minusValue(JLabel labelCounter,JLabel label)
    {
        if(label.equals(largeLabel))
        {
            if(valueLarge==0){return;}
            valueLarge--;
            labelCounter.setText(String.valueOf(valueLarge));
        }
        else if(label.equals(smallLabel))
        {
            if(valueSmall==0){return;}
            valueSmall--;
            labelCounter.setText(String.valueOf(valueSmall));
        }
        totalLabel.setText(receipt());
    }

    private void loadToppingsLarge(JComboBox<String>top)
    {
        top.addItem("Select Toppings");
        try
        {
            for(String toppings:FileLoader.loadToppings())
            {
                top.addItem(toppings);
            }
        }catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Data did not load","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        catch(URISyntaxException e){return;}
        top.setSelectedIndex(0);
    }

    private void loadToppingsSmall(JComboBox<String>top)
    {
        top.addItem("Select Toppings");
        try
        {
            for(String toppings:FileLoader.loadToppings())
            {
                top.addItem(toppings);
            }
        }catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Data did not load","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        catch(URISyntaxException e){return;}
        top.setSelectedIndex(0);
    }

    private void loadDrizzleSmall(JComboBox<String>top)
    {
        top.addItem("Select Drizzles");
        try
        {
            for(String drizzle:FileLoader.loadDrizzle())
            {
                top.addItem(drizzle);
            }
        }catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Data did not load","Error",JOptionPane.ERROR_MESSAGE);
            return;
        } 
        catch(URISyntaxException e){return;}
        top.setSelectedIndex(0);
    }

    private void loadDrizzleLarge(JComboBox<String>top)
    {
        top.addItem("Select Drizzles");
        try
        {
            for(String drizzle:FileLoader.loadDrizzle())
            {
                top.addItem(drizzle);
            }
        }catch(IOException e)
        {
            JOptionPane.showMessageDialog(this, "Data did not load","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        catch(URISyntaxException e){return;}
        top.setSelectedIndex(0);
    }

    public void toLanding()
    {
        int choice=JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
        if(choice==JOptionPane.YES_OPTION)
        {
            valueLarge = 0;
            valueSmall = 0;
            counterLabelLarge.setText("0");
            counterLabelSmall.setText("0");
            toppingsLarge.setSelectedIndex(0);
            toppingsSmall.setSelectedIndex(0);
            drizzleLarge.setSelectedIndex(0);
            drizzleSmall.setSelectedIndex(0);
            instructionsArea.setText("");
            totalLabel.setText("0.00");
            orderBtn.setText("Order");
            orderBtn.setBackground(BACKGROUND);
            orderBtn.setForeground(TEXT);
            orderBtn.removeActionListener(orderBtn.getActionListeners()[0]);
            orderBtn.addActionListener(e->orderHandler());
            allFilled = false;
            
            window.showPanel("Landing");
        }
    }

    private JSeparator separate()
    {
        separator=new JSeparator();
        separator.setBackground(BTN_HEADERS);
        separator.setForeground(BTN_HEADERS);
        return separator;
    }

    private void checkAllField()
    {
        checkField=new KeyAdapter() {
            public void keyReleased(KeyEvent e)
            {
                changeColor();
            }
        };
        
        toppingsLarge.addActionListener(e->changeColor());
        totalLabel.addKeyListener(checkField);
        toppingsSmall.addActionListener(e->changeColor());
        drizzleLarge.addActionListener(e->changeColor());
        drizzleSmall.addActionListener(e->changeColor());
    }

    private void changeColor()
    {
        String total = totalLabel.getText();
        String toppinglarge = (String) toppingsLarge.getSelectedItem();
        String toppingsmall = (String) toppingsSmall.getSelectedItem();
        String drizzlesmall = (String) drizzleSmall.getSelectedItem();
        String drizzlelarge = (String) drizzleLarge.getSelectedItem();

        allFilled = !total.equals("0.00") &&
                    !toppinglarge.equals("Select Toppings") &&
                    !toppingsmall.equals("Select Toppings") &&
                    !drizzlelarge.equals("Select Drizzles") &&
                    !drizzlesmall.equals("Select Drizzles");
        
        if(allFilled)
        {
            orderBtn.setBackground(Color.ORANGE);
            orderBtn.setForeground(Color.white);
        }
    }

    private DataManager dm;
    private Window window;
    private int valueLarge,valueSmall;
    private JButton btnAddLarge,btnMinusLarge,btnAddSmall,btnMinusSmall;
    private JComboBox<String> toppingsLarge,toppingsSmall,drizzleSmall,drizzleLarge;
    private JLabel quantityLabelSmall,quantityLabelLarge,counterLabelLarge,counterLabelSmall,toppingLabelLarge,toppingLabelSmall,largeLabel,smallLabel,drizzleLabelSmall,drizzleLabelLarge;

    private JMenu menu;
    private JLabel totalLabel;
    private JSeparator separator;
    private JButton orderBtn;
    private JTextArea instructionsArea;
    private final int WIDTHLOGO=200;
    private final int HEIGHTLOGO=200;
    private final int AREAROWS=4;
    private final Dimension AREASIZE=new Dimension(Integer.MAX_VALUE, 100);
    private final Dimension BTNSIZE=new Dimension(40,50);
    private final Dimension BTNORDERSIZE=new Dimension(Integer.MAX_VALUE,80);
    private final Dimension FIELDSIZE=new Dimension(Integer.MAX_VALUE,80);
    private final Color BTN_HEADERS=new Color(0xBA, 0x75, 0x17);
    private final Color BACKGROUND=new Color(0xFA, 0xEE, 0xDA);
    private final Color TEXT=new Color(0x41, 0x24, 0x02);
    private final Font TEXTTITLE=new Font("Georgia", Font.BOLD, 23);
    private final Font TEXTINPUT=new Font("Trebuchet MS", Font.PLAIN, 13);
    private final Font TEXTLABEL=new Font("Trebuchet MS", Font.BOLD, 20);
    private final Font TEXTBTN=new Font("Arial",Font.BOLD,18);
    private final Dimension LOGOSIZE=new Dimension(320,320);
    private boolean allFilled;
    private KeyAdapter checkField;
}