package nap;

public class Pattern {
    public static void main(String[] args) {
        int n = 5;
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                //Printing the numbers!!
                System.out.print(col);
            }
            System.out.println();
        } //Deciding till what number
        for (int row = n - 1; row >= 1; row--) {
            for (int col = 1; col <= row; col++) {
                //Printing the numbers!!
                System.out.print(col);
            }
            System.out.println();
        }
    }

}
