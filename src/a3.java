public class a3 {

        public static int[] bubbleSort(int[] arr){

            for(int i = 0; i < arr.length - 1; i++){

                boolean swapped = false;

                System.out.println("Pass " + (i + 1) + ":");

                for(int j = 0; j < arr.length - 1 - i; j++){

                    if(arr[j] > arr[j + 1]){

                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;

                        swapped = true;
                    }
                }

                for(int k = 0; k < arr.length; k++){
                    System.out.print(arr[k] + " ");
                }
                System.out.println("\n");

                if(!swapped){
                    System.out.println("Early Exit triggered (array already sorted)");
                    break;
                }

                if(i == 2){
                    break;
                }
            }

            return arr;
        }

        public static void main(String[] args){

            int[] arr = {47, 77, 20, 39, 55, 67, 80, 95, 70, 29};

            arr = bubbleSort(arr);

            System.out.println("Final Output:");

            for(int i = 0; i < arr.length; i++){
                System.out.println(arr[i]);
            }
        }
    }
