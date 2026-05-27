package GUI;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.Timer;
import Helper.ImageLoader;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

public class Landing extends JPanel{

    public Landing(Window window)
    {
        setLayout(new BoxLayout(this,BoxLayout.Y_AXIS));
        setBackground(BACKGROUND);
        label=new JLabel("UniServe");
        label.setFont(TEXTLABEL);
        label.setForeground(BTN_HEADERS);
        label.setAlignmentX(CENTER_ALIGNMENT);

        add(Box.createVerticalStrut(150));
        loadBar=new JProgressBar();
        loadBar.setMaximumSize(LOADSIZE);
        loadBar.setForeground(BTN_HEADERS);
        loadBar.setStringPainted(true);
        loadBar.setAlignmentX(CENTER_ALIGNMENT);
        add(fieldLogo());
        add(Box.createVerticalStrut(10));
        add(label);
        add(Box.createVerticalStrut(10));
        add(loadBar);
        addHierarchyListener(e->{
            if(isShowing())
            {
                load(window);
            }
        });
    }

    private void load(Window window)
    {
        if(time!=null&&time.isRunning())
        {
            time.stop();
        }
        
        value=0;
        loadBar.setValue(0);

        time=new Timer(15,e->{
            if(value<100)
            {
                value++;
                loadBar.setValue(value);
                return;
            }
            time.stop();
            finishLoading(window);
        });
        time.start();
    }

    private void finishLoading(Window window)
    {
        window.showPanel("Opening");
    }

    private JPanel fieldLogo()
    {
        JLabel label=new JLabel(ImageLoader.loadUniLogo(WIDTHLOGO, HEIGHTLOGO));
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

    private JProgressBar loadBar;
    private JLabel label;
    private Timer time;
    private int value=0;
    private final Dimension LOADSIZE=new Dimension(290,30);
    private final Color BTN_HEADERS=new Color(0xBA, 0x75, 0x17);
    private final Color BACKGROUND=new Color(0xFA, 0xEE, 0xDA);
    private final Font TEXTLABEL=new Font("Trebuchet MS", Font.BOLD, 20);
    private final Dimension LOGOSIZE=new Dimension(300,300);
    private final int HEIGHTLOGO=300,WIDTHLOGO=300;
}
