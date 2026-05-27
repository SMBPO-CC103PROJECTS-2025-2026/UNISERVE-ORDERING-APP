package Helper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;

public class FileLoader {
    private static ArrayList<String>locations=new ArrayList<String>();
    private static ArrayList<String>drizzles=new ArrayList<String>();
    private static ArrayList<String>toppings=new ArrayList<String>();
    private static ArrayList<String>deliveryTime =new ArrayList<String>();

    public static ArrayList<String> loadDrizzle() throws IOException,URISyntaxException
    {
        File file=new File(FileLoader.class.getResource("/Files/Drizzles/Drizzles.txt").toURI());
        if(!file.exists()){file.createNewFile();}
        BufferedReader reader=new BufferedReader(new FileReader(file));
        String line;
        while((line=reader.readLine())!=null)
        {
            drizzles.add(line);
        }
        reader.close();
        return drizzles;
    }

    public static ArrayList<String> loadDeliveryTime() throws IOException
    {
        File file=new File("deliverTimes.txt");
        if(!file.exists()){file.createNewFile();}
        BufferedReader reader=new BufferedReader(new FileReader(file));
        String line;
        while((line=reader.readLine())!=null)
        {
            deliveryTime.add(line);
        }
        reader.close();
        return deliveryTime;
    }

    public static ArrayList<String> loadToppings() throws IOException,URISyntaxException
    {
        File file=new File(FileLoader.class.getResource("/Files/Toppings/Toppings.txt").toURI());
        if(!file.exists()){file.createNewFile();}
        BufferedReader reader=new BufferedReader(new FileReader(file));
        String line;
        while((line=reader.readLine())!=null)
        {
            toppings.add(line);
        }
        reader.close();
        return toppings;
    }

    public static ArrayList<String> loadLocation() throws IOException,URISyntaxException
    {
        File file=new File(FileLoader.class.getResource("/Files/Locations/Locations.txt").toURI());
        if(!file.exists()){file.createNewFile();}
        BufferedReader read=new BufferedReader(new FileReader(file));
        String line;
        while((line=read.readLine())!=null)
        {
            locations.add(line);
        }
        read.close();
        return locations;
    }
}
