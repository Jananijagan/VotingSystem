package vote.app;
public class voting {

    String voterId = "TN12345";

    public void vote(String id, int age)
            throws InvalidAgeException, InvalidVoterIdException {

        if (!id.equals(voterId)) {
            throw new InvalidVoterIdException("Invalid Voter ID");
        }

        if (age < 18) {
            throw new InvalidAgeException("Not Eligible to Vote");
        }

        if (age > 120) {
            throw new InvalidAgeException("Invalid Age");
        }

        System.out.println("Voting Successful");
    }
}