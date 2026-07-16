package Basic.Basic_Recursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Sum_of_first_N_number {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());

        System.out.println("Sum of first N number is: " + sum(num));
    }

    public static int sum(int num) {
        if (num == 0)
            return 0;

        return num + sum(num - 1);
    }
}
