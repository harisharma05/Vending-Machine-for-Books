import java.io.*;
import java.util.*;
import java.nio.file.Files;

// used gai to generate javadoc and then rewrote in own words

/**
 * {@code Press} represents a publishing press taht manages printing and storage of books
 * The press can print new edition of books, maintain a catalogue of books and fulfill book requests
 */
public class Press{
    private Map<String,Integer> edition;
    private Map<String,List<Book>> shelf;
    private int shelfSize;
    private String pathToBookDir;

    /**
     * Constructs a new {@code Press} with the specified path to the book directory and 
     * shelf size. The constructor attempts to load the existing books in the specified directory
     * 
     * @param pathToBookDir the path to the directory containing book files
     * @param shelfSize the maximum number of books allowed per shelf
     */
    public Press(String pathToBookDir, int shelfSize){
        this.pathToBookDir = pathToBookDir;
        this.shelfSize=shelfSize;
        this.shelf=new HashMap<>();
        this.edition=new HashMap<>();
        try{
            File directory=new File(pathToBookDir);
            File[] files=directory.listFiles();
            if(files!=null){
                for(File file:files){
                    if(file.isFile()){
                        String id = file.getName();
                        shelf.put(id, new ArrayList<>());
                        edition.put(id, 0);
                    }
                }
            }
        } catch(Exception e){
            this.shelf=new HashMap<>();
            this.edition=new HashMap<>();
        }
    }
    
    /**
     * Prints a new edition of the book specified from its id.
     * The books content is read from the corresponding file and a new {@link Book} object is created
     * 
     * @param the id of the book to print
     * @param edition the book edition to print
     * @return a new {@link Book} object representing the printed book
     * @throws IOException if there is an error reading the books file
     * @throws IllegalArgumentException if the book id is not found in the press
     */
    protected Book print(String id, int edition) throws IOException{
        if(!shelf.containsKey(id)){
            throw new IllegalArgumentException("Id not in print: "+id);
        }
        File file = new File(pathToBookDir, id);
        String totalTxt= Files.readString(file.toPath());
        String[] lines = totalTxt.split("\\r?\\n");
        String title = null;
        String author = null;
        int initialPos=-1;
        for(int i=0; i<lines.length; i++){
            String line = lines[i].trim();
            if(line.indexOf("Title: ")==0){
                title=line.substring(7).trim();
            } else if(line.indexOf("Author: ")==0){
                author=line.substring(8).trim();
            } else if(line.contains("*** START OF")){
                initialPos=i+1;
                break;
            }
        }
        if(title==null || author== null || initialPos==-1){
            throw new IOException("Missing data in: "+id);
        }
        String fullText=String.join("\n",Arrays.copyOfRange(lines,initialPos,lines.length)).trim();
        return new Book(title, author, fullText, edition);
    }

    /**
     * Returns a list of the book ids in the press catalogue
     * 
     * @return a list of book ids
     */
    public List<String> getCatalogue(){
        return new ArrayList<>(shelf.keySet());
    }

    /**
     * Requests a specified number of books from the press. If the shelf doesn't
     * contain any books, the press will print additional copies
     * 
     * @param id the id of the book to request
     * @param amount the number of books to request
     * @return a list of the requested books
     * @throws IllegalArgumentException if the book id is not found in the press
     */
    public List<Book> request(String id, int amount){
        List<Book> requestBooks=new ArrayList<>();
        if(!shelf.containsKey(id)){
            throw new IllegalArgumentException("Id not in print "+id);
        }
        int shelfBooks=shelf.get(id).size();
        if(shelfBooks>=amount){
            for(int i =0; i<amount; i++){
                requestBooks.add(shelf.get(id).remove(0));
            }
        } else{
            for(int i=0; i<shelfBooks; i++){
                requestBooks.add(shelf.get(id).remove(0));
            }
            int printBooks=amount-requestBooks.size();
            int currEdition=edition.get(id);
            int newEdition=currEdition+1;
            edition.put(id,newEdition);
            for(int i=0; i<printBooks; i++){
                try{
                    Book newBook=print(id,newEdition);
                    requestBooks.add(newBook);
                } catch(IOException e){
                    return new ArrayList<>();
                }
            }
            while(shelf.get(id).size()<shelfSize){
                try{
                    Book newBook=print(id, newEdition);
                    shelf.get(id).add(newBook);
                } catch(IOException e){
                    return requestBooks;
                }
            }
        }
        return requestBooks;
    }
}