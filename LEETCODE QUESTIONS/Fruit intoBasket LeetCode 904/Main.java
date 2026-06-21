import java.util.*;

class Main {

    public static int totalFruit(int[] fruits) {
        int lastFruit = -1;
        int secondLastFruit = -1;
        int count = 0;
        int currentMax = 0;
        int max = 0;
        for (int fruit : fruits) {
            if (fruit == lastFruit || fruit == secondLastFruit) {
                currentMax++;
            } else {
                currentMax = count + 1;
            }
            if (fruit == lastFruit) {
                count++;
            } else {
                count = 1;
                secondLastFruit = lastFruit;
                lastFruit = fruit;
            }
            max = Math.max(max, currentMax);
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] fruits = new int[n];
        for (int i = 0; i < n; i++) {
            fruits[i] = sc.nextInt();
        }
        System.out.println(totalFruit(fruits));

    }
}