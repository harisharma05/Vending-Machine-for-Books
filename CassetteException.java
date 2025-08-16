// used gai to generate javadoc and then rewrote in own words

/**
 * {@code CassetteException} is a custom exception that is thrown when
 * a cassette error occurs
 * It extends {@link RuntimeException}, so it is unchecked
 */
public class CassetteException extends RuntimeException{
    /**
     * Constructs a new {@code CassetteException} with the specified 
     * error message
     * 
     * @param message the detail message, which will be saved for later usage
     */
    public CassetteException(String message){
        super(message);
    }
}