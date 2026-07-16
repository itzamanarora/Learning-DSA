package Basic.Basic_Recursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Factorial_of_a_Number {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        System.out.println("Factorial of " + num + " is : " + findFactorial(num));
    }

    public static int findFactorial(int num) {
        if (num == 0)
            return 0;

        return num * findFactorial(num - 1);
    }
}
