

public class LambdaDemo {
    public static void main(String[] args) {
        Igreet greet=(username)-> username;
        String user=greet.greetMessage("Sumi");
        System.out.println(user);
    }

}
