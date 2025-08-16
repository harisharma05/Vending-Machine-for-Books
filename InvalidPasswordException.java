// used gai to generate javadoc and then rewrote in own words

/**
 * {@code InvalidPasswordException} is a custom exception that is thrown
 * when an invalid password is entered
 * It extends {@link RuntimeException}, so it is unchecked
 */
public class InvalidPasswordException extends RuntimeException{
    /**
     * Constructs a new {@code InvalidPasswordException} with the specified
     * error message
     * 
     * @param message the detail message, which is saved for later usage
     */
    public InvalidPasswordException(String message){
        super(message);
    }
}