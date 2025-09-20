public class CountRepeat {
    public static void main(String[]args){
        int num=1223425;
        int count=0;
        while(num>0){
            int rem=num%10;
        if(rem==2){
            count++;
        }
        num/=10;

        }
        System.out.println("the no 2 repeats "+count+" "+"times");
    }
}
