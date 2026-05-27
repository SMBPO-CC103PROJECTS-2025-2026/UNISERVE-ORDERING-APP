package GUI;
import DataManager.DataManager;
import Helper.FileLoader;
import Helper.ImageLoader;
import Validator.CheckValid;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.net.URISyntaxException;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;

public class Register extends JPanel{

    public Register(Window window)
    {
        this.dm=DataManager.getInstance();
        this.window=window;
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        setBackground(BACKGROUND);
        setAlignmentX(CENTER_ALIGNMENT);
        setBorder(BorderFactory.createEmptyBorder(0, 30, 30, 30));

        labelTitle=new JLabel("Register");
        labelTitle.setAlignmentX(CENTER_ALIGNMENT);
        labelTitle.setFont(TEXTTITLE);
        labelTitle.setForeground(BTN_HEADERS);

        nameField=new JTextField(20);
        ((AbstractDocument)nameField.getDocument()).setDocumentFilter(new CheckValid(STRINGCONDITION));

        location=new JComboBox<String>();
        loadLocation(location);
        location.setMaximumRowCount(5);

        numberField=new JTextField(12);
        ((AbstractDocument)numberField.getDocument()).setDocumentFilter(new CheckValid(INTCONDITION));

        passwordField=new JPasswordField(20);

        submit=new JButton("Submit");
        submit.addActionListener(e->registerhandler());

        backBtn=new JButton("Back");
        backBtn.addActionListener(e->toOpening());

        add(header());
        add(Box.createVerticalStrut(20));
        add(labelTitle);
        add(Box.createVerticalStrut(40));
        add(field("Name:", nameField));
        add(field("Location: ",location));
        add(field("Phone Number: ",numberField));
        add(field("Password: ",passwordField));
        add(Box.createVerticalStrut(30));
        add(fieldBtn(submit,backBtn));

        checkAllField();
    }

    private JPanel field(String labelText, JComponent comp)
    {
        JPanel panel=new JPanel();
        JLabel label=new JLabel(labelText);

        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND);
        panel.setAlignmentX(CENTER_ALIGNMENT);

        label.setFont(TEXTLABEL);
        label.setForeground(TEXT);
        label.setAlignmentX(LEFT_ALIGNMENT);
        comp.setFont(TEXTINPUT);
        comp.setForeground(TEXT);
        comp.setMaximumSize(FIELDSIZE);
        comp.setAlignmentX((LEFT_ALIGNMENT));
        comp.setBackground(BACKGROUND);
        comp.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(comp);
        panel.add(Box.createVerticalStrut(15));
        return panel;
    }

    private JPanel fieldBtn(JButton comp, JButton comp2)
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
        comp.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                if(!allFilled)
                {
                    comp.setBackground(BTN_HEADERS);
                    comp.setForeground(Color.WHITE);
                }
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                if(!allFilled)
                {
                    comp.setBackground(BACKGROUND);
                    comp.setForeground(TEXT);
                }
            }
        });

        comp2.setFont(TEXTBTN);
        comp2.setForeground(TEXT);
        comp2.setBackground(BACKGROUND);
        comp2.setMaximumSize(BTNSIZE);
        comp2.setAlignmentX((CENTER_ALIGNMENT));
        comp2.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        comp2.setFocusPainted(false);
        comp2.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                if(!allFilled)
                {
                    comp2.setBackground(BTN_HEADERS);
                    comp2.setForeground(Color.WHITE);
                }
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                if(!allFilled)
                {
                    comp2.setBackground(BACKGROUND);
                    comp2.setForeground(TEXT);
                }
            }
        });

        panel.add(comp);
        panel.add(Box.createVerticalStrut(10));
        panel.add(comp2);
        return panel;
    }

    private void registerhandler(){
        String phoneNumber=numberField.getText();
        String name=nameField.getText();
        String password=new String(passwordField.getPassword());
        String selectedLocation=(String)location.getSelectedItem();

        if(phoneNumber.isEmpty()||name.isEmpty()||password.isEmpty()||selectedLocation.equals("Select Location"))
        {
            JOptionPane.showMessageDialog(this,"Please fill all the fields","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
        else if(!CheckValid.checkNumber(phoneNumber))
        {
            JOptionPane.showMessageDialog(this,"Please enter a valid\nPhilippine phone number","Invalid phone number",JOptionPane.ERROR_MESSAGE);
            numberField.setText("");
            revertBtnColor();
            return;
        }
        else if(!CheckValid.checkName(name))
        {
          JOptionPane.showMessageDialog(this,"Name must contain letters only\ncannot include numbers or special characters","Invalid name",JOptionPane.ERROR_MESSAGE);
          nameField.setText("");
          revertBtnColor();
          return;
        }
        JOptionPane.showMessageDialog(this,"Successfully created an account");
        dm.registerUser(name, phoneNumber, password, selectedLocation);
        toLogin();
    }

    private void toLogin()
    {
        String name = nameField.getText();
        window.setUserName(name);
        nameField.setText("");
        numberField.setText("");
        passwordField.setText("");
        location.setSelectedIndex(0);
        revertBtnColor();
        window.showPanel("Login");
    }

    private void toOpening()
    {
        nameField.setText("");
        numberField.setText("");
        passwordField.setText("");
        location.setSelectedIndex(0);
        revertBtnColor();
        window.showPanel("Opening");
    }

    private void loadLocation(JComboBox<String>box)
    {
        box.addItem("Select Location");
        try
        {
            for(String location:FileLoader.loadLocation())
            {
                box.addItem(location);
            }
        }catch(IOException e){JOptionPane.showMessageDialog(null, "Data did not load","Error",JOptionPane.ERROR_MESSAGE); return;}
        catch(URISyntaxException e){return;}
        box.setSelectedIndex(0);
    }

    private void checkAllField()
    {
        checkField=new KeyAdapter() {
            public void keyReleased(KeyEvent e)
            {
                changeColor();
            }
        };
        passwordField.addKeyListener(checkField);
        numberField.addKeyListener(checkField);
        nameField.addKeyListener(checkField);
        location.addActionListener(e->changeColor());
    }

    private void changeColor()
    {
        String phoneNumber=numberField.getText();
        String name=nameField.getText();
        String password=new String(passwordField.getPassword());
        String selectedLocation=(String)location.getSelectedItem();

        allFilled =
            !phoneNumber.isEmpty()&&
            !name.isEmpty()&&
            !password.isEmpty()&&
            !selectedLocation.equals("Select Location");

        if(allFilled)
        {
            submit.setBackground(BTN_HEADERS);
            submit.setForeground(Color.WHITE);
        }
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

    private void revertBtnColor()
    {
        submit.setBackground(BACKGROUND);
        submit.setForeground(TEXT);
    }

    private DataManager dm;
    private Window window;
    private boolean allFilled;
    private JButton submit,backBtn;
    private JPasswordField passwordField;
    private JTextField numberField,nameField;
    private JComboBox<String> location;
    private JLabel labelTitle;
    private final int HEIGHT=150,WIDTH=150;
    private final Dimension BTNSIZE=new Dimension(320,50);
    private final Dimension FIELDSIZE=new Dimension(Integer.MAX_VALUE,40);
    private KeyAdapter checkField;
    private final Color BTN_HEADERS=new Color(0xBA, 0x75, 0x17);
    private final Color BACKGROUND=new Color(0xFA, 0xEE, 0xDA);
    private final Color TEXT=new Color(0x41, 0x24, 0x02);
    private final Font TEXTTITLE=new Font("Georgia", Font.BOLD, 23);
    private final Font TEXTINPUT=new Font("Trebuchet MS", Font.PLAIN, 15);
    private final Font TEXTLABEL=new Font("Trebuchet MS", Font.BOLD, 20);
    private final Font TEXTBTN=new Font("Arial",Font.BOLD,18);
    private final Dimension HEADERLOGOSIZE=new Dimension(150,150);
    private final Dimension HEADERSIZE=new Dimension(320,150);
    private final String STRINGCONDITION="String";
    private final String INTCONDITION="Int";
}
