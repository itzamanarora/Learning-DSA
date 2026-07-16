package Basic.Basic_Recursion;

public class Print_N_to_1_using_Backtracking {
    public static void main(String[] args) {
        int num = 3;
        printNumber(num, 1);
    }

    public static void printNumber(int num, int current) {
        if (current > num)
            return;

        printNumber(num, current + 1);
        System.out.print(current);
    }
}
