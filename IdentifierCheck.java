package Work;
import java.util.*;
public class IdentifierCheck {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an identifier: ");
        String identifier = sc.nextLine();

        if(isKeyword(identifier)){
            System.out.println(identifier + " is a keyword, not a valid identifier.");
        }
        else if(isValidIdentifier(identifier)){
            System.out.println(identifier + " is a valid identifier.");
        } else {
            System.out.println(identifier + " is not a valid identifier.");
        }
    }

    public static boolean isKeyword(String identifier) {
        String[] keywords = {
            "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "enum", "extends", "final", "finally", "float",
            "for", "if", "implements", "import", "instanceof", "int", "interface", "long", "native", "new",
            "null", "package", "private", "protected", "public", "return", "short", "static", "strictfp",
            "super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void", "volatile",
            "while"
        };
        for(String keyword : keywords){
            if(keyword.equals(identifier)){
                return true;
            }
        }
        return false;
    }

    public static boolean isValidIdentifier(String identifier) {
        // Check if the identifier is not empty and starts with a letter or underscore
        if (identifier == null || identifier.isEmpty()) {
            return false;
        }
        if (!Character.isLetter(identifier.charAt(0)) && identifier.charAt(0) != '_') {
            return false;
        }
        // Check the rest of the identifier
        for (int i = 1; i < identifier.length(); i++) {
            char c = identifier.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
}
