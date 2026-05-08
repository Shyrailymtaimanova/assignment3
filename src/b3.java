public class b3 {

    public static void binarySearch(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            System.out.println("Low: " + low +
                    " High: " + high +
                    " Mid: " + mid);

            if (arr[mid] == target) {

                System.out.println("Target found at index: " + mid);
                return;

            } else if (target > arr[mid]) {

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        System.out.println("Target not found");
    }

    public static void main(String[] args) {

        int[] arr = {20, 29, 39, 47, 55, 67, 70, 77, 80, 95};

        int target = 77;

        binarySearch(arr, target);
    }
}