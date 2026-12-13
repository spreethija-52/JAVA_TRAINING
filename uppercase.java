import java.util.*;

public class Main {
    public static void main(String[] args) 
    {
      Scanner sc=new Scanner(System.in);
      String s=sc.next();
      boolean flag=true;
      for(int i=0;i<s.length();i++)
      {
        char c=s.charAt(i);
        if(!(c>='A'&&c<='Z'))
        {
          flag=false;
        }
      }
      System.out.print(flag);
    }
}
