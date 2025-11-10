package Work;
import java.util.*;

public class FirstSet {
    static Map<Character, List<String>> grammar = new HashMap<>();
    static Set<Character> result = new HashSet<>();

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of productions:");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.println("Enter the productions:");
        for (int i = 1; i <= n; i++) {
            String production = sc.nextLine();
            char lhs = production.charAt(0);
            String rhs[] = production.substring(3).split("\\|");
            grammar.put(lhs, Arrays.asList(rhs));
        }
        for (char key : grammar.keySet()) {
            result.clear();
            findFirst(key);
            System.out.println("First(" + key + ") = " + result);
        }
    }

    public static void findFirst(char key) {

        if (!Character.isUpperCase(key)) {
            result.add(key);
            return;
        }
        for (String prod : grammar.get(key)) {
            char c = prod.charAt(0);
            findFirst(c);
        }
    }
}
