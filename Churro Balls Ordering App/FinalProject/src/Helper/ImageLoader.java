package Helper;
import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;

public class ImageLoader {
  private static final String LOGOPATH="/Resources/Logo/UniServeLogo.png";
  private static final String LANDINGLOGOPATH="/Resources/LoadingImage/open.png";
  private static final String LOADINGOPEN2="/Resources/LoadingImage/open2.png";
  private static final String LOADQRCODE="/Resources/QR/QR.jpeg";

  public static ImageIcon loadUniLogo(int width,int height)
  {
    URL resource=ImageLoader.class.getResource(LOGOPATH);
    ImageIcon icon=new ImageIcon(resource);
    editImage=icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(editImage);
  }

  public static ImageIcon loadLandingLogo(int width,int height)
  {
    URL resource=ImageLoader.class.getResource(LANDINGLOGOPATH);
    ImageIcon icon=new ImageIcon(resource);
    editImage=icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(editImage);
  }

  public static ImageIcon loadOpeningLogo(int width,int height)
  {
    URL resource=ImageLoader.class.getResource(LOADINGOPEN2);
    ImageIcon icon=new ImageIcon(resource);
    editImage=icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(editImage);
  }

  public static ImageIcon loadQrCode(int width,int height)
  {
    URL resource=ImageLoader.class.getResource(LOADQRCODE);
    ImageIcon icon=new ImageIcon(resource);
    editImage=icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
    return new ImageIcon(editImage);
  }

  private static Image editImage;
}
