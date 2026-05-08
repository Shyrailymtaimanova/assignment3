public class b1 {

    public static void linearSearch(int[] arr, int target) {

        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {

            comparisons++;

            System.out.println("Checking: " + arr[i]);

            if (arr[i] == target) {

                System.out.println("Target found at index: " + i);
                System.out.println("Comparisons made: " + comparisons);

                return;
            }
        }

        System.out.println("Target not found");
    }

    public static void main(String[] args) {

        int[] arr = {47, 77, 20, 39, 55, 67, 80, 95, 70, 29};

        int target = 70;

        linearSearch(arr, target);
    }
}