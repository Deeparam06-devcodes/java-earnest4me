public class ArraySum {
    public static void main(String[] args) {
        int[] arr = {20, 30, 40, 78, 96};
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Sum of elements: " + sum);
    }
}
