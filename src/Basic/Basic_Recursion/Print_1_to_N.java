package Basic.Basic_Recursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Print_1_to_N {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());

        printNumber(1, num);
    }

    public static void printNumber(int current, int num) {
        if (current <= num) {
            System.out.print(current);
            printNumber(current + 1, num);
        }
    }
}
