package Basic.Basic_Recursion;

public class Print_1_to_N_using_Backtracking {

    public static void main(String[] args) {
        int num = 5;
        printNumber(num);
    }

    public static void printNumber(int num) {
        if (num == 0)
            return;

        printNumber(num - 1);
        System.out.print(num);
    }
}
