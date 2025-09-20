import java.sql.SQLOutput;

 class Variables{
//    public static void numbers(int...n){
//        System.out.println("the number of arguments" +" "+n.length);
//        System.out.println("the numbers are: ");
//        for(int a:n){
//            System.out.println(a+"");
//        }
//
//    }
         public static void strings(String...s){
        System.out.println("the number of arguments" +" "+s.length);
        System.out.println("the numbers are: ");
        for(String a:s){
            System.out.println(a+" ");
        }

    }
}
public class  VarArgs{

 public static void main(String[] args) {
    Variables.strings("hello");
    Variables.strings("hello","sumi","morning");
    Variables.strings("hellooo");


 }

        }

















