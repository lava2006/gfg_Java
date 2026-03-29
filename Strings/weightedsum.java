import java.util.*;

public class weightedsum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();//abc
        str = str.toLowerCase();  // convert to lowercase
        
        int sum = 0;
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // Check if the character is a lowercase letter
            if (ch >= 'a' && ch <= 'z') {
                int value = ch - 'a' + 1;  // Calculate the weighted value (a=1, b=2, ..., z=26)
                sum = sum + value;
            }
        }
        
        System.out.println("Sum of weighted value: " + sum); //6
    }
}