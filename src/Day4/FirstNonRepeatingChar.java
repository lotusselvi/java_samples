package Day4;
import java.util.Scanner;

public class FirstNonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            boolean repeating = false;

          
            for (int j = 0; j < input.length(); j++) {
                if (i != j && input.charAt(j) == ch) {
                    repeating = true;
                    break;
                }
            }

            if (!repeating) {
                System.out.println("First non-repeating character: " + ch);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating character found.");
        }

        sc.close();
    }
}
