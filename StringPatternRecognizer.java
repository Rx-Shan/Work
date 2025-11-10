package Work;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class StringPatternRecognizer {
    
    public static boolean matchPattern(String str) {
        // Pattern 'a'
        if (str.equals("a")) {
            System.out.println("Matched pattern 'a'");
            return true;
        }
        
        // Pattern 'a*b+' - zero or more 'a' followed by one or more 'b'
        else if (str.equals("abb")) {
            System.out.println("Matched pattern 'abb'");
            return true;
        }

        else if (str.matches("a*b+")) {
            System.out.println("Matched pattern 'a*b+'");
            return true;
        }
        // Pattern 'abb'
        return false;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the string: ");
        String str = sc.nextLine();
        
        if (matchPattern(str)) {
            System.out.println("String " + str + " matches pattern " );
        } else {
            System.out.println("String " + str + " does not match pattern ");
        }
        
        sc.close();
    }
}
