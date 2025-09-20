import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        //find largest of three numbers
        Scanner input=new Scanner(System.in);
//Q:find largest of 3 nos
        int a=input.nextInt();
        int b=input.nextInt();
        int c=input.nextInt();
//method 1
//        int max=a;
//        if(b>max){
//            max=b;
//        }
//        if(c>max){
//            max=c;
//        }


// method 2
//        int max=0;
//        if(a>b){
//            max=a;
//        }
//        else{
//            max=b;
//        }
//        if(c>max){
//            max=c;
//        }
//method 3
        int max=Math.max(c,Math.max(a,b));
        System.out.println("the largest is:"+max);



    }
}