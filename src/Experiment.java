import java.util.Scanner;

public class Experiment {
    public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int[] arr = new int[5];
            arr[0] = 0;
            arr[1] = 0;
            arr[2] = 233;
            arr[4] = 3;

            arr[3] = in.nextInt();
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Index " + i + ": " + arr[i]);
        }
    }
}
