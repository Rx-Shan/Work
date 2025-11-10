package Work;
import java.util.HashSet;
import java.util.Scanner;
public class ValidOperators {
    private static final HashSet<String> validOperators = new HashSet<>();
    static{
        validOperators.add("+");
        validOperators.add("-");
        validOperators.add("*");
        validOperators.add("/");
        validOperators.add("%");
        validOperators.add("++");
        validOperators.add("=");
        validOperators.add("--");
        validOperators.add("==");
        validOperators.add("!=");
        validOperators.add(">");
        validOperators.add("<");
        validOperators.add(">=");
        validOperators.add("<=");
        validOperators.add("&&");
        validOperators.add("||");
        validOperators.add("!");
    }
    public static boolean isValidOperator(String operator) {
        return validOperators.contains(operator);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an operator: ");
        String operator = sc.nextLine();

        if(isValidOperator(operator)){
            System.out.println(operator + " is a valid operator.");
        } else {
            System.out.println(operator + " is not a valid operator.");
        }
    }
}
