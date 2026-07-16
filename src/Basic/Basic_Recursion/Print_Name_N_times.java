package Basic.Basic_Recursion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Print_Name_N_times {
    public static void main(String[] args) throws IOException {

        // Creating Buffer Reader Object
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a number:");
        int num = Integer.parseInt(br.readLine());

        printName(num);
    }

    public static void printName(int num) {
        if (num > 0) {
            System.out.println("Aman");
            printName(num-1);
        }
    }
}
