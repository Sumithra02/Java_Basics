import java.util.Scanner;
public class TwoDim {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int rows=in.nextInt();
        System.out.println("Enter the no of columns : ");
        int col=in.nextInt();
        int[][] arr=new int[rows][col];
        System.out.println("Enter the elements in an array : ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=in.nextInt();
            }
        }
        System.out.println(" the elements in an array are: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<col;j++){
                System.out.print(arr[i][j]);

            }
            System.out.println();
        }

    }
}
