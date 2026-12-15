import java.util.*;
public class Main()
{
public static void main(String[]args)
{
Scanner sc=new Scanner(Systen.in);
String s = sc.next();
s=s.replaceAll("[aeiou]","");
System.out.print(s);
}
}
