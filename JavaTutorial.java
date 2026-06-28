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

        boolean isAuthenticated=false;
        boolean isAdmin = true ;
        
        if (isAuthenticated){
            System.out.println("Authenticated users can have access, checking admin permission");
            if (isAdmin){
                System.out.println("You are also admin: Access Granted");
            }
            else{
                System.out.println("Sorry: Only admins have access to these resources");
            }
        }
        else{
            System.out.println("You must be authenticated to have access");
        }

        // Switch statements in Java
        String you = "me";
        String name1;
        switch (you) {
            case "me":
                name1="Jay";
                break;
        
            default:
                name1="Unidentified";
                break;

        }
        System.out.println(name1);

    }
}