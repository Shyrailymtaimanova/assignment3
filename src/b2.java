public class b2 {

    static class Pair {

        int min;
        int max;

        Pair(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    public static Pair findMinMax(int[] arr, int low, int high) {

        if (low == high) {
            return new Pair(arr[low], arr[low]);
        }

        if (high == low + 1) {

            if (arr[low] < arr[high]) {
                return new Pair(arr[low], arr[high]);
            } else {
                return new Pair(arr[high], arr[low]);
            }
        }

        int mid = (low + high) / 2;

        Pair left = findMinMax(arr, low, mid);
        Pair right = findMinMax(arr, mid + 1, high);


        int min = Math.min(left.min, right.min);
        int max = Math.max(left.max, right.max);

        return new Pair(min, max);
    }

    public static void main(String[] args) {

        int[] arr = {47, 77, 20, 39, 55, 67, 80, 95, 70, 29};

        Pair result = findMinMax(arr, 0, arr.length - 1);

        int range = result.max - result.min;

        System.out.println("Maximum: " + result.max);
        System.out.println("Minimum: " + result.min);
        System.out.println("Range: " + range);
    }
}