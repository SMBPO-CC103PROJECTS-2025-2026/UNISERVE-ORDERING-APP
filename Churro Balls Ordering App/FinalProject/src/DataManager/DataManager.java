package DataManager;
import DataHandling.BST;
import FileHandler.FileHandler;
import Helper.EmailSender;
import Users.Account;
import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataManager implements FileHandler {
    private BST bst;
    private List<String>order=new ArrayList<String>();
    private List<String>cancelOrder=new ArrayList<String>();
    private Account currentuser=new Account("Guest","","",000000,"");
    private static DataManager instance=null;

    private DataManager()
    {
        bst=new BST();
        loadData();
    }

    public static DataManager getInstance()
    {
        if(instance==null)
        {
            instance=new DataManager();
        }
        return instance;
    }

    public void registerUser(String name,String phoneNumber,String password,String location)
    {
        bst.insertData(new Account(name,location,password,generateUserId(),phoneNumber));
        saveData();
    }

    public boolean loginUser(String name,String password)
    {
        if(!bst.verifyAcc(name, password)){return false;}
        currentuser=bst.getAccount(name);
        return true;
    }

    private Account getCurrentUser()
    {
      return currentuser;
    }

    public void takeOrder(String small, String large, String smallQnty, String largeQnty, String amount, String instructions, String toppingsLarge, String toppingsSmall, String drizzleLarge, String drizzleSmall)
    {
        String userName=getCurrentUser().getName();
        String userNumber=getCurrentUser().getPhoneNumber();
        saveLog(small, large, smallQnty, largeQnty, amount, instructions, toppingsLarge, toppingsSmall, drizzleLarge, drizzleSmall,userName,userNumber);
    }

    private void saveLog(String small, String large, String smallQnty, String largeQnty, String amount, String instructions, String toppingsLarge, String toppingsSmall, String drizzleLarge, String drizzleSmall,String userName,String userPhone)
    {
        order.add("Product: "+small+" | Quantity: "+smallQnty+" | Product: "+large+" | Quantity: "+largeQnty+"\n"+
                  "Drizzle and Toppings small: "+drizzleSmall+" and "+toppingsSmall+"\n"+"Drizzle and Toppings large: "+
                   drizzleLarge+" and "+toppingsLarge+"\n"+
                  "Special Instructions: "+instructions+"\n"+
                  "Total amount: "+amount+"\n"+
                  "User Information: "+"\n"+
                  "Phone Number: "+userPhone+"\n"+
                  "Name: "+userName
        );

        EmailSender.sendOrder(order.get(order.size()-1));
        saveOrderData(order);
    }

    public void cancelOrder()
    {
        String userName=getCurrentUser().getName();
        String userNumber=getCurrentUser().getPhoneNumber();
        saveCanceledLog(userName, userNumber);
    }

    private void saveCanceledLog(String userName, String userNumber)
    {
        cancelOrder.add("UserName: "+userName+"\n"+
                        "User Phone number: "+userNumber+"\n"+
                        "Status: "+"Canceled order"
        );

        EmailSender.sendCancelOrder(cancelOrder.get(cancelOrder.size()-1));
        saveCancelOrderData(cancelOrder);
    }

    @Override
    public void saveCancelOrderData(List<String>data)
    {
        try
        {
            File file=new File(DataManager.class.getResource("/Files/Orders/CanceledOrders.txt").toURI());
            BufferedWriter writer=new BufferedWriter(new FileWriter(file,true));
            for(String log:data)
            {
                writer.write(log);
                writer.newLine();
                writer.newLine();
            }
            writer.close();
        }catch(IOException e){JOptionPane.showMessageDialog(null,"Data did not save"); return;}
        catch(URISyntaxException e){return;}
    }

    @Override
    public void saveOrderData(List<String>data)
    {
        try
        {
            File file=new File(DataManager.class.getResource("/Files/Orders/Orders.txt").toURI());
            BufferedWriter writer=new BufferedWriter(new FileWriter(file,true));
            for(String log:data)
            {
                writer.write(log);
                writer.newLine();
                writer.newLine();
            }
            writer.close();
        }catch(IOException e){JOptionPane.showMessageDialog(null,"Data did not save"); return;}
        catch(URISyntaxException e){return;}
    }

    @Override
    public void saveData()
    {
        try
        {
            File file=new File(DataManager.class.getResource("/Files/Accounts/AccData.txt").toURI());
            BufferedWriter writer=new BufferedWriter(new FileWriter(file,true));
            bst.saveData(writer);
            writer.close();
        }catch(IOException e){JOptionPane.showMessageDialog(null, "Data did not load", "Error", JOptionPane.ERROR_MESSAGE);}
        catch(URISyntaxException e){return;}
    }

    @Override
    public void loadData()
    {
        try
        {
            File file=new File(DataManager.class.getResource("/Files/Accounts/AccData.txt").toURI());
            BufferedReader reader=new BufferedReader(new FileReader(file));
            String line;
            while((line=reader.readLine())!=null)
            {
                String[] parts=line.split(",");
                String name=parts[0];
                int id=Integer.parseInt(parts[1]);
                String password=parts[2];
                String location=parts[3];
                String phoneNumber=parts[4];
                bst.insertData(new Account(name,location,password,id,phoneNumber));
            }
            reader.close();
        }catch(IOException e){JOptionPane.showMessageDialog(null,"Data did not load", "Error",JOptionPane.ERROR_MESSAGE); return;}            
        catch(URISyntaxException e){return;}
    }

    public String getCurrentUserName()
    {
      return currentuser.getName();
    }

    private Random rand=new Random();

    private int generateUserId()
    {
        int id;
        do{
            id=rand.nextInt(900000)+100000;
        }while(bst.check(id));
        return id;
    }
}
