import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        String N = "";

        System.out.print("Enter your birth month [1-12]: ");

        if(in.hasNextInt()) {
            birthMonth = in.nextInt();
            in.nextLine();
            System.out.println("Your birth month is " + birthMonth);
        }
        else {
            N = in.nextLine();
            in.nextLine();
            System.out.println("You entered an invalid input: " + N + "\nPlease enter a number [1-12]");
        }


    }
}