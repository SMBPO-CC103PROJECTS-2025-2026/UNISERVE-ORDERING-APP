package GUI;
import DataManager.DataManager;
import Helper.ImageLoader;
import Validator.CheckValid;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;

public class Login extends JPanel {

    public Login(Window window)
    {        
        this.dm=DataManager.getInstance();
        this.window=window;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(0,30,30,30));

        add(header());
        add(Box.createVerticalStrut(20));        
        titleText=new JLabel("Login");
        titleText.setFont(TEXTTITLE);
        titleText.setForeground(BTN_HEADERS);
        titleText.setAlignmentX(CENTER_ALIGNMENT);
        add(titleText);

        add(Box.createVerticalStrut(30));

        nameField=new JTextField();
        ((AbstractDocument)nameField.getDocument()).setDocumentFilter(new CheckValid(STRINGCONDITION));
        add(field("Name: ",nameField));

        passwordField=new JPasswordField();
        add(field("Password: ",passwordField));

        add(Box.createVerticalStrut(30));
        
        loginBtn=new JButton("Login");
        loginBtn.addActionListener(e->loginHandler());
        add(fieldBtn(loginBtn));

        backBtn=new JButton("Back");
        backBtn.addActionListener(e->toOpening());
        add(fieldBtn(backBtn));
        checkAllField();
    }

    private JPanel field(String labelText, JComponent comp)
    {
        JPanel panel=new JPanel();
        JLabel label=new JLabel(labelText);

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND);
        panel.setAlignmentX(CENTER_ALIGNMENT);

        label.setFont(TEXTLABEL);
        label.setForeground(TEXT);
        label.setAlignmentX(LEFT_ALIGNMENT);
        comp.setMaximumSize(FIELDSIZE);
        comp.setFont(TEXTINPUT);
        comp.setForeground(TEXT);
        comp.setAlignmentX(LEFT_ALIGNMENT);
        comp.setBackground(BACKGROUND);
        comp.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));

        add(Box.createVerticalStrut(15));
        panel.add(label);
        add(Box.createVerticalStrut(5));
        panel.add(comp);
        return panel;
    }

    private JPanel fieldBtn(JButton comp)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND);
        panel.setAlignmentX(CENTER_ALIGNMENT);

        comp.setFont(TEXTBTN);
        comp.setForeground(TEXT);
        comp.setBackground(BACKGROUND);
        comp.setMaximumSize(BTNSIZE);
        comp.setAlignmentX((CENTER_ALIGNMENT));
        comp.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        comp.setFocusPainted(false);
        comp.addMouseListener(new MouseAdapter() 
        {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                if(allFilled){return;}
                comp.setBackground(BTN_HEADERS);
                comp.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                if(allFilled){return;}
                comp.setBackground(BACKGROUND);
                comp.setForeground(TEXT);
            }
        });

        panel.add(comp);
        panel.add(Box.createVerticalStrut(10));
        return panel;
    }

    private void loginHandler()
    {
        String name=nameField.getText();
        String password=new String(passwordField.getPassword());
        
        if(name.isEmpty()||password.isEmpty())
        {
            JOptionPane.showMessageDialog(this,"All fields must be fill","Error",JOptionPane.ERROR_MESSAGE);
            nameField.setText("");
            passwordField.setText("");
            revertBtnColor();
            return;
        }
        else if(!dm.loginUser(name,password))
        {
            JOptionPane.showMessageDialog(this,"Wrong name or password","Error",JOptionPane.ERROR_MESSAGE);
            nameField.setText("");
            passwordField.setText("");
            revertBtnColor();
            return;
        }
        toOrder();
    }

    private void toOpening()
    {
        String name = nameField.getText();
        window.setUserName(name);
        nameField.setText("");
        passwordField.setText("");
        revertBtnColor();
        allFilled=false;
        window.showPanel("Opening");
    }

    private void toOrder()
    {
        String name = nameField.getText();
        window.setUserName(name);
        nameField.setText("");
        passwordField.setText("");
        revertBtnColor();
        allFilled=false;
        window.showPanel("Order");
    }

    private void checkAllField()
    {
        checkField=new KeyAdapter() {
            public void keyReleased(KeyEvent e){changeColor();}
        };
        passwordField.addKeyListener(checkField);
        nameField.addKeyListener(checkField);
    }

    private void changeColor()
    {
        String name=nameField.getText();
        String password=new String(passwordField.getPassword());

        allFilled =
            !name.isEmpty()&&
            !password.isEmpty();
        
        if(allFilled)
        {
            loginBtn.setBackground(BTN_HEADERS);
            loginBtn.setForeground(Color.white);
        }
    } 

    private void revertBtnColor()
    {
        loginBtn.setBackground(BACKGROUND);
        loginBtn.setForeground(TEXT);
    }

    private JPanel header()
    {
        JPanel header=new JPanel();
        header.setLayout(new BoxLayout(header,BoxLayout.Y_AXIS));
        header.setBackground(BACKGROUND);
        header.setAlignmentX(CENTER_ALIGNMENT);
        header.setMaximumSize(HEADERSIZE);

        JLabel labelLogo=new JLabel(ImageLoader.loadUniLogo(WIDTH, HEIGHT));
        labelLogo.setMaximumSize(HEADERLOGOSIZE);
        labelLogo.setBackground(BACKGROUND);
        labelLogo.setAlignmentX(CENTER_ALIGNMENT);

        header.add(labelLogo);
        return header;
    }

    private final int HEIGHT=150,WIDTH=150;
    private KeyAdapter checkField;
    private Window window;
    private DataManager dm;
    private boolean allFilled;
    private JLabel titleText;
    private JButton loginBtn, backBtn;
    private JPasswordField passwordField;
    private JTextField nameField;
    private final Dimension BTNSIZE=new Dimension(320,50);
    private final Dimension FIELDSIZE=new Dimension(Integer.MAX_VALUE,40);
    private final Color BTN_HEADERS=new Color(0xBA, 0x75, 0x17);
    private final Color BACKGROUND=new Color(0xFA, 0xEE, 0xDA);
    private final Color TEXT=new Color(0x41, 0x24, 0x02);
    private final Font TEXTTITLE=new Font("Georgia", Font.BOLD, 24);
    private final Font TEXTINPUT=new Font("Trebuchet MS", Font.PLAIN, 15);
    private final Font TEXTLABEL=new Font("Trebuchet MS", Font.BOLD, 20);
    private final Font TEXTBTN=new Font("Arial",Font.BOLD,18);
    private final Dimension HEADERLOGOSIZE=new Dimension(150,150);
    private final Dimension HEADERSIZE=new Dimension(320,150);
    private final String STRINGCONDITION="String";
}
