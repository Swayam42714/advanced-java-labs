package u1_graphics.basics;

import java.util.Scanner;

public class Palendrome{
    public static void checker() {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();

        if (isPalindrome(cleanedStr)) {
            System.out.println("\"" + str + "\" is a palindrome.");
        } else {
            System.out.println("\"" + str + "\" is NOT a palindrome.");
        }

        sc.close();
    }

    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
