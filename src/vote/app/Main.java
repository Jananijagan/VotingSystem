package vote.app;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        voting v = new voting();

        try {

            System.out.print("Enter Voter ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();

            v.vote(id, age);

        } 
        catch (InvalidVoterIdException e) {
            System.out.println(e.getMessage());
        } 
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}