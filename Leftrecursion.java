package Work;
import java.util.*;
public class Leftrecursion {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a production");
        String production = sc.nextLine();

        char left=production.charAt(0);
        String parts[] = production.substring(3).split("\\|");
        String alpha="",beta="";
        boolean flag=false;
        for(String p:parts){
            if(p.charAt(0)==left){
                alpha=p.substring(1);
                flag=true;
            }
            else{
                beta=p;
            }
        if(flag){
            System.out.println("Left recursion possible");
            System.out.println("New productions are:");
            System.out.println(left+"->"+beta+left+"'");
            System.out.println(left+"'->"+alpha+left+"'|ε");
        }
        }
    }
}
