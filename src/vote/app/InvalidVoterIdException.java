package vote.app;
public class InvalidVoterIdException extends Exception {

    public InvalidVoterIdException(String message) {
        super(message);
    }
}