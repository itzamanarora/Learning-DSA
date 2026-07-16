package Basic.Basic_Recursion;

public class Check_if_String_is_Palindrome {
    public static void main(String[] args) {
        String value = "ABCDCBA";

        if (checkPalindrome(value)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }

    public static boolean checkPalindrome(String value) {
        value = value.toLowerCase();
        value = value.replaceAll("[^a-z0-9]", "");
        int left = 0;
        int right = value.length() - 1;

        return helper(value, left, right);
    }

    public static boolean helper(String value, int left, int right) {
        if (left >= right)
            return true;

        if (value.charAt(left) != value.charAt(right))
            return false;

        return helper(value, left + 1, right - 1);
    }
}
