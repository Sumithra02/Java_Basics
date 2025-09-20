public class ReturningArrays {
    public static void main(String[] args) {
        int[] arr=method();
        for(int i:arr){
            System.out.println("the  numbers are:"+" "+i+" ");
        }

    }


public static int[] method(){
        return new int[]{1, 2, 3, 4};

}
}