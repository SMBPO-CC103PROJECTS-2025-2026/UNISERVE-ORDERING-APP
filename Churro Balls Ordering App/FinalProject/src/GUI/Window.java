package GUI;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Window extends JFrame {
    private JLabel welcomeLabel;
    private JLabel dateTimeLabel;
    private JPanel topPanel;
    private String currentUserName = "Guest";

    public Window()
    {
        setSize(385,700);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createTopPanel();
        add(topPanel, BorderLayout.NORTH);
        topPanel.setVisible(false);
        

        orderPanel=new JPanel(new BorderLayout());
        scrolly=new JScrollPane(new Order(this));
        scrolly.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrolly.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        orderPanel.add(scrolly,BorderLayout.CENTER);

        divs=new CardLayout();
        mainPanel=new JPanel(divs);
        mainPanel.add(new Login(this),"Login");
        mainPanel.add(new Register(this),"Register");
        mainPanel.add(new Landing(this),"Landing");
        mainPanel.add(orderPanel,"Order");
        mainPanel.add(new Opening(this),"Opening");
        divs.show(mainPanel,"Landing");
        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);
        
        startDateTimeUpdater();
    }

    private void createTopPanel() {
        topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(2, 1));
        topPanel.setBackground(new Color(255, 228, 196));
        topPanel.setBorder(BorderFactory.createEmptyBorder(8, 5, 5, 5));
        
        // Welcome label
        welcomeLabel = new JLabel();
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 11));
        welcomeLabel.setForeground(new Color(139, 69, 19));
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);
        
        // Date and time label
        updateDateTimeLabel();
        dateTimeLabel.setFont(new Font("Arial", Font.PLAIN, 9));
        dateTimeLabel.setForeground(new Color(100, 100, 100));
        dateTimeLabel.setHorizontalAlignment(JLabel.CENTER);
        
        topPanel.add(welcomeLabel);
        topPanel.add(dateTimeLabel);
        
        updateWelcomeMessage();
    }
    
    public void setUserName(String name) {
        this.currentUserName = name;
        saveLastUser(name);
        updateWelcomeMessage();
    }
    
    public String getCurrentUserName() {
        return currentUserName;
    }
    
    private void updateWelcomeMessage() {
        String welcomeText;
        if (currentUserName.equals("Guest")) {
            welcomeText = "Welcome, Guest! Please login or register.";
        } else {
            welcomeText = "Welcome back, " + currentUserName + "!";
        }
        welcomeLabel.setText(welcomeText);
    }
    
    private void updateDateTimeLabel() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        String formattedDateTime = now.format(formatter);
        
        if (dateTimeLabel == null) {
            dateTimeLabel = new JLabel(formattedDateTime);
        } else {
            dateTimeLabel.setText(formattedDateTime);
        }
    }
    
    private void startDateTimeUpdater() {
        Thread updater = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(60000);
                    javax.swing.SwingUtilities.invokeLater(() -> updateDateTimeLabel());
                } catch (InterruptedException e) {
                    break;
                }
            }
        });
        updater.setDaemon(true);
        updater.start();
    }

    public void showPanel(String name)
    {
        divs.show(mainPanel,name);
        updateDateTimeLabel();
        
        if (name.equals("Landing")) {
            topPanel.setVisible(false);
        } else {
            topPanel.setVisible(true);
        }
    }
    
    public String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm-yyyy HH:mm:ss");
        return now.format(formatter);
    }
    
    private void saveLastUser(String username) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("lastuser.txt"))) {
            writer.println(username);
        } catch (Exception e) {

        }
    }
    
    public void logout() {
        this.currentUserName = "Guest";
        saveLastUser("");
        updateWelcomeMessage();
        showPanel("Login");
    }

    private JPanel mainPanel,orderPanel;
    private JScrollPane scrolly;
    private CardLayout divs; 
}