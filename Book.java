// used gai to generate javadoc and then rewrote in own words

/**
 * The {@code Book} class represents a book with title, author, content and edition
 * It provides methods to retrieve these attributes
 */
public class Book{
    private String title;
    private String author;
    private String content;
    private int edition;
    /**
     * Returns the title of the book
     * 
     * @return the title of the book
     */
    public String getTitle(){
        return title;
    }
    /**
     * Returns the author of the book
     * 
     * @return the author of the book
     */
    public String getAuthor(){
        return author;
    }
    /**
     * Returns the content of the book
     * 
     * @return the content of the book
     */
    public String getContent(){
        return content;
    }
    /**
     * Returns the books edition number
     * 
     * @return the books edition number
     */
    public int getEdition(){
        return edition;
    }
    /**
     * Constructs a {@code Book} object with the Book attributes
     * 
     * @param t the title of the book
     * @param a the author of the book
     * @param c the content of the book
     * @param e the books edition number
     */
    public Book(String t, String a, String c, int e){
        title = t;
        author = a;
        content = c;
        edition = e;
    }
    /**
     * Calculates the number of pages in the book based on the contents
     * length
     * 
     * @return the number of pages in the book
     */
    public int getPages(){
        int size = content.length();
        return (int)Math.ceil(size/666.0);
    }
    /**
     * Returns a string representation of the book
     * 
     * @return a string representation of the book
     */
    public String toString(){
        return "Title: " + title + "\n" + 
               "Author: " + author + "\n" + 
               "Edition: " + edition;
    }
}