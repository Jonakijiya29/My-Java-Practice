public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 8, 2, 9};
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > firstMax) {
                secondMax = firstMax;
                firstMax = arr[i];
            } else if (arr[i] > secondMax && arr[i] != firstMax) {
                secondMax = arr[i];
            }
        }
        System.out.println("The second largest number is: " + secondMax);
    }
}
