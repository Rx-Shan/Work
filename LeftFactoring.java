package Work;
import java.util.*;
public class LeftFactoring {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a production");
        String production = sc.nextLine();

        char left=production.charAt(0);
        String parts[]=production.substring(3).split("\\|");

        int i=0;
        String a=parts[0];
        String b=parts[1];
        while(i<a.length() && i<b.length() && a.charAt(i)==b.charAt(i)){
            i++;
        }
        if(i==0){
            System.out.println("Left factoring not possible");
        }
        else{
            System.out.println("Left factoring possible");
            String alpha=a.substring(0,i);
            String beta1=a.substring(i);
            String beta2=b.substring(i);
            System.out.println("New productions are:");
            System.out.println(left+"->"+alpha+left+"'");
            System.out.println(left+"'->"+beta1+"|"+beta2);
        }
    }
}
