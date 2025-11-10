package Work;
import java.util.*;
public class CommentRecognizer
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line: ");
        String s = sc.nextLine().trim();
        
        if(s.startsWith("//"))
            System.out.println("single line comment");
        else if(s.startsWith("/*") && s.endsWith("*/"))
            System.out.println("multi line comment");
        else if(s.contains("//"))
            System.out.println("contains single line comment");
        else if(s.contains("/*") && s.contains("*/"))
            System.out.println("contains multi line comment");
        else
            System.out.println("not comment");

        sc.close();
    }
}