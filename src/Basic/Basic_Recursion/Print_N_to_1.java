package Basic.Basic_Recursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Print_N_to_1 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());

        printNumber(num);
    }

    public static void printNumber(int num) {
        if (num > 0) {
            System.out.print(num + " ");
            printNumber(num - 1);
        }
    }
}
