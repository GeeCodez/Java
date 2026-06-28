import java.util.Scanner;


public class JavaTutorial{
    public static void main(String [] args){
        Scanner input = new Scanner (System.in);
        int weather = input.nextInt();
        input.close();

        if (weather==1){
            System.out.println("Please take an umbrealla");
        }
        else if (weather==2){
            System.out.println("Please wear sunglasses");

        }
        else {
            System.out.println("Just Go out normally");
        }

        int time=20;
        String result = (time<18)? "Good day" : "Good evening" ;
        System.out.println(result);

        String message = (time < 12) ? "Good morning."
               : (time < 18) ? "Good afternoon."
               : "Good evening.";
        System.out.println(message);
    }
}