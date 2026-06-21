import java.util.*;

public class Main {
    public static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int next = -1;
            for (int j = 1; j < n; j++) {
                int a = (i + j) % n;
                if (arr[a] > arr[i]) {
                    next = arr[a];
                    break;
                }
            }

            result[i] = next;
        }

        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = nextGreaterElements(arr);
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}