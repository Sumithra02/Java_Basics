
public class Arrays {
    // Driver method
    public static void main(String args[])
    {

        int[][] arr = { { 1, 2 }, { 3, 4 } };

        // Printing the Array
        for (int i = 0; i < 2; i++){
            for (int j = 0; j < 2; j++)
                System.out.print(arr[i][j] + " ");

              System.out.println();
        }
//        int arr[] = { 3, 1, 2, 5, 4 };
//
//        // passing array to method m1
//       sum(arr);

    }

//    public static void sum(int[] arr)
//    {
//        // getting sum of array values
//        int sum = 0;
//
////        for (int i = 0; i < arr.length; i++)
////            sum += arr[i];
//        for(int i:arr){
//            sum+=i;
//        }
//
//        System.out.println("sum of array values : " + sum);
//    }
}