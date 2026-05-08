public class a1 {

        public static int partition(int[] arr, int low, int high) {

            int pivot = arr[low];
            int i = low + 1;

            System.out.println("Pivot chosen: " + pivot);

            for (int j = low + 1; j <= high; j++) {

                if (arr[j] < pivot) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                    System.out.println("Swapped " + arr[j] + " and " + arr[i]);
                    i++;
                }
            }

            int temp = arr[low];
            arr[low] = arr[i - 1];
            arr[i - 1] = temp;

            System.out.println("Final pivot swap: " + pivot + " moved to index " + (i - 1));

            return i - 1;
        }

        public static void main(String[] args) {

            int[] arr = {47, 77, 20, 39, 55, 67, 80, 95, 70, 29};

            System.out.println("Initial Array:");
            printArray(arr);

            int pivotIndex = partition(arr, 0, arr.length - 1);

            System.out.println("\nArray after partition:");
            printArray(arr);

            System.out.println("\nFinal Pivot Position: " + pivotIndex);
        }

        public static void printArray(int[] arr) {
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

