package GUI;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import Helper.ImageLoader;
import java.awt.event.MouseEvent;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.net.URI;

public class Opening extends JPanel {

public Opening(Window window)
    {
        this.window=window;
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        setBackground(BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30,30,30,30));

        title=new JLabel("UniServe");
        title.setForeground(BTN_HEADERS);
        title.setFont(TEXTTITLE);
        title.setAlignmentX(CENTER_ALIGNMENT);
        
        btnLogin=new JButton("Login");
        btnLogin.addActionListener(e->toLogin());
        btnRegister=new JButton("Register");
        btnRegister.addActionListener(e->toRegister());
        btnVisitWebsite=new JButton("Visit our website");
        btnVisitWebsite.addActionListener(e->visitWebsite());

        add(Box.createVerticalStrut(30));
        add(title);
        add(Box.createVerticalStrut(100));
        add(fieldLogo());
        add(topbtnField(btnLogin,btnRegister));
        add(Box.createVerticalStrut(5));
        add(bottombtnField(btnVisitWebsite));
    }

    private JPanel bottombtnField(JButton comp)
    {
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(CENTER_ALIGNMENT);
        panel.setBackground(BACKGROUND);
        
        comp.setMaximumSize(UNDERBTNSIZE);
        comp.setBackground(BACKGROUND);
        comp.setBorder(BorderFactory.createLineBorder(BTN_HEADERS,2,true));
        comp.setFocusPainted(false);
        comp.setFont(TEXTBTN);
        comp.setForeground(TEXT);
        comp.setAlignmentX(CENTER_ALIGNMENT);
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

        panel.add(comp);
        return panel;
    }

    private JPanel topbtnField(JButton comp,JButton comp2)
    {
        JPanel panel=new JPanel(new FlowLayout(FlowLayout.CENTER,5,0));
        panel.setBackground(BACKGROUND);
        panel.setAlignmentX(CENTER_ALIGNMENT);
        panel.setMaximumSize(new Dimension(400,60));
        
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

        panel.add(comp);
        panel.add(comp2);
        return panel;
    }

    private JPanel fieldLogo()
    {
        JLabel label=new JLabel(ImageLoader.loadOpeningLogo(WIDTHLOGO, HEIGHTLOGO));
        JPanel panel=new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(BACKGROUND);
        label.setMaximumSize(LOGOSIZE);
        label.setBackground(BACKGROUND);
        label.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(label);
        add(Box.createVerticalStrut(15));

        return panel;
    }

    private void toLogin()
    {
        window.showPanel("Login");
    }

    private void toRegister()
    {
        window.showPanel("Register");
    }

    private void visitWebsite()
    {
        try
        {
            Desktop.getDesktop().browse(
                new URI("https://uniserve-1-b7176.web.app/")
            );
        }catch(Exception e)
        {
            JOptionPane.showMessageDialog(this, "Website did not load\nTry our QR code instead","QR Code",JOptionPane.INFORMATION_MESSAGE,ImageLoader.loadQrCode(WIDTH, HEIGHT));
            return;
        }
    }

    private Window window;
    private JButton btnLogin,btnRegister,btnVisitWebsite;
    private final Dimension BTNSIZE=new Dimension(150,50);
    private final Dimension UNDERBTNSIZE=new Dimension(310,50);
    private final Color BTN_HEADERS=new Color(0xBA, 0x75, 0x17);
    private final Color BACKGROUND=new Color(0xFA, 0xEE, 0xDA);
    private final Color TEXT=new Color(0x41, 0x24, 0x02);
    private final Font TEXTBTN=new Font("Arial",Font.BOLD,18);
    private final Dimension LOGOSIZE=new Dimension(300,300);
    private final Font TEXTTITLE=new Font("Georgia", Font.BOLD, 24);
    private final int HEIGHT=160,WIDTH=160;
    private final int HEIGHTLOGO=300,WIDTHLOGO=300;
    private JLabel title;
}
