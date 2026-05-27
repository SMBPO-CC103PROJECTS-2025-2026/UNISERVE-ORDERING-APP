package Validator;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class CheckValid extends DocumentFilter {
  private static final String VALIDNUMBER="^(09|639)\\d{9}$";
  private static final String VALIDNAME="^[a-zA-Z\\s'-]+$";
  private static final String VALIDNUMBERTYPING="^[0-9+]{0,13}$";
  private String regex;


  public CheckValid(String condition)
  {
    if(condition.equals("String")){this.regex=VALIDNAME;}
    else if(condition.equals("Int")){this.regex=VALIDNUMBERTYPING;}
  }

  public void replace(FilterBypass document, int posOfTheCursor, int lengthOfTheText, String text, AttributeSet designs) throws BadLocationException
  {
    if(text.matches(regex)||text.isEmpty())
    {
      super.replace(document,posOfTheCursor,lengthOfTheText,text,designs);
    }
  }

  public static boolean checkName(String name)
  {
    return name.matches(VALIDNAME);
  }

  public static boolean checkNumber(String number)
  {
    return number.matches(VALIDNUMBER);
  }
}   
