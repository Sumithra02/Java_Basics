import java.util.Scanner;
public class CaseCheck {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        char letter=in.next().trim().charAt(0);
        if(letter>='a'&& letter<='z'){
            System.out.println("the letter "+ letter +" "+"is in lower case");
        }
        else
        {
            System.out.println("the letter "+ letter +" "+"is in upper case");
    }
}}
