package Helper;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.swing.JOptionPane;

public class EmailSender {
    private static final String API_KEY=""; //hello ma'am, tinanggal namin yung API key for privacy

    public static void sendOrder(String message)
    {
        try
        {
            URL url = new URL(API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            String clear=message.replace("\n","\\n");
            String body="{\"message\":\""+clear+"\"}";

            OutputStream os = conn.getOutputStream();
            os.write(body.getBytes());
            os.flush();
            os.close();

            int response=conn.getResponseCode();
            if(response<200||response>200)
            {
              JOptionPane.showMessageDialog(null, "Message did not send","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Message did not send","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
    }

    public static void sendCancelOrder(String message)
    {
        try
        {
            URL url = new URL(API_KEY);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            String clear=message.replace("\n","\\n");
            String body="{\"message\":\""+clear+"\"}";

            OutputStream os = conn.getOutputStream();
            os.write(body.getBytes());
            os.flush();
            os.close();

            int response=conn.getResponseCode();
            if(response<200||response>200)
            {
              JOptionPane.showMessageDialog(null, "Message did not send","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null, "Message did not send","Error",JOptionPane.ERROR_MESSAGE);
            return;
        }
    }
}
