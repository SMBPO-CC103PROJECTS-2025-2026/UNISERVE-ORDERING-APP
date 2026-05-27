package Helper;

public class Transaction {
  private static final double SMALLPRICE=10.0;
  private static final double LARGEPRICE=20.0;

  public static String calculateTotalAmount(double qntySmall,double qntyLarge)
  {
    double totalSmall=qntySmall*SMALLPRICE;
    double totalLarge=qntyLarge*LARGEPRICE;

    double totalAmount=totalSmall+totalLarge;
    return format(totalAmount);
  }

  private static String format(double total)
  {
    return String.format("%.2f",total);
  }
}
