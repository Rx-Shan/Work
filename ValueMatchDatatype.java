package Work;
import java.util.*;
public class ValueMatchDatatype{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value: ");
        String value = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter a datatype (int, float, double, char, boolean, String): ");
        String datatype = sc.nextLine();
        if(checkDatatype(value, datatype)){
            System.out.println("The value matches the datatype.");
        } else {
            System.out.println("The value does not match the datatype.");
        }
    }

    public static boolean checkDatatype(String value, String datatype){
        switch(datatype.toLowerCase()){
            case "int":
                return value.matches("-?\\d+");
            case "float":
                return value.matches("-?\\d*\\.\\d+");
            case "char":
                return value.length()==1;
            case "boolean":
                return value.equalsIgnoreCase("true") || value.equalsIgnoreCase("false");
            case "String":
                return true;
            default:
                return false;
        }
    }
}
