import java.util.List;
import java.util.ArrayList;

// used gai to generate javadoc and then rewrote in own words

/**
 * {@code VendingMachine} represents a vending machine that stores and sells
 * books. it includes functionality for inserting coins, buying books,
 * restocking shelves and managing the safe
 */
public class VendingMachine{
    private List<Book> shelf;
    private double locationFactor;
    private int cassette;
    private int safe;
    private String password;
    
    /**
     * Constructs a new {@code VendingMachine} with a specific locationFactor
     * and password
     * 
     * @param locationFactor the location factor affecting book prices
     * @param password the password required for restocking and accessing the safe
     */
    public VendingMachine(double locationFactor, String password){
        this.locationFactor = locationFactor;
        this.password = password;
        this.cassette = 0;
        this.safe = 0;
        this.shelf = new ArrayList<>();
    }

    /**
     * Returns the current amount of money in the cassette
     * 
     * @return the current amount of money in the cassette
     */
    public int getCassette(){
        return cassette;
    }

    /**
     * Inserts a coin into the vending machine. Only valid coin denominations
     * are accepted
     * 
     * @param coin the denomination of the inserted coin
     * @throws IllegalArgumentException if the coin denomination is invalid
     */
    public void insertCoin(int coin){
        int[] validity = {1, 2, 5, 10, 20, 50, 100, 200};
        boolean valid = false;
        for(int i = 0; i < validity.length; i++){
            if(validity[i] == coin){
                valid = true;
            }
        }
        if(!valid){
            throw new IllegalArgumentException("Invalid Denomination");
        }
        cassette += coin;
    }

    /**
     * Cancels the current transaction and returns the amount in the cassette.
     * The cassette is reset to zero after the cancelled transaction
     * 
     * @return the amount in the cassette before the cancellation
     */
    public int cancel(){
        int original = cassette;
        cassette = 0;
        return original;
    }

    /**
     * Restocks the vending machine with a specified list of books. The restock
     * can only occur with the correct password
     * 
     * @param books the list of books to restock
     * @param password the password to access restocking
     * @throws InvalidPasswordException if the provided password is incorrect
     */
    public void restock(List<Book> books, String password){
        if(this.password.equals(password)){
            for(int i = 0; i <books.size(); i++){
                shelf.add(books.get(i));
            }
        } else{
            throw new InvalidPasswordException("Invalid Password");
        }
    }

    /**
     * Empties the safe and returns the amount of money stored. Safe is reset
     * to 0 after the operation. Requires correct password to access safe
     * 
     * @param password the password to verify access to the safe
     * @return the amount of money in the safe before it was emptied
     * @throws InvalidPasswordException if the provided password is incorrect
     */
    public int emptySafe(String password){
        if(this.password.equals(password)){
            int former = safe;
            safe = 0;
            return former;
        } else{
            throw new InvalidPasswordException("Invalid Password");
        }
    }

    /**
     * Returns a list of the book catalogue, with each book's details in string format
     * 
     * @return the list of book details as strings
     */
    public List<String> getCatalogue(){
        List<String> catalogue = new ArrayList<>();
        for(int i = 0; i < shelf.size(); i++){
            catalogue.add(shelf.get(i).toString());
        }
    return catalogue;
    }

    /**
     * Returns the price of the book at the specified index on the shelf/
     * The prive is calculated as the number of pages in the book * location factor
     * rounded up to the nearest integer
     * 
     * @param index the index of the book in the shelf
     * @return the price of the book
     * @throws IndexOutOfBoundsException if the index is out of bounds
     */
    public int getPrice(int index){
        if(index<0 || index>=shelf.size()){
            throw new IndexOutOfBoundsException("Invalid index");
        }
        Book book = shelf.get(index);
        double initialPrice = book.getPages() * locationFactor;
        return (int)Math.ceil(initialPrice);
    }

    /**
     * Buys the book at the specified index on the shelf. Book cost is decucted
     * from the cassette, and the corresponding amount is added to the safe
     * 
     * @param index the index of the book on the shelf
     * @return the purchased book
     * @throws IndexOutOfBoundsException if the index is out of bounds
     * @throws CassetteException if there are insufficient funds in the cassette
     */
    public Book buyBook(int index){
        if(index<0 || index>=shelf.size()){
            throw new IndexOutOfBoundsException("Invalid index");
        }
        Book book = shelf.get(index);
        double initialPrice = book.getPages() * locationFactor;
        int price = (int)Math.ceil(initialPrice);
        if(cassette >= price){
            cassette -= price;
            safe += price;
            return shelf.remove(index);
        } else{
            throw new CassetteException("Insufficient Funds");
        }
    }
}