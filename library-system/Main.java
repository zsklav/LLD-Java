import java.util.HashMap;

class Book{
    int Id;
    String Title;
}

class Library{
    private HashMap<Integer, Book> books = new HashMap<>();

    public boolean addBook(Book book){
        if (books.containsKey(book.Id)){
            return false;
        }else{
            books.put(book.Id,book);
            return true;
        }
    }

    public Book getBook(int id){
        return books.get(id);
    }

    public boolean containsBook(int id){
        return books.containsKey(id);
    }
}

public class Main{
    public static void main(String[] args){
        Library library = new Library();
        int id = Integer.parseInt(System.console().readLine("Enter book ID: "));
        String title = System.console().readLine("Enter book title: ");
        Book book = new Book();
        book.Id = id;
        book.Title = title;
        if (library.containsBook(book.Id)){
            System.out.println("Book with ID " + book.Id + " already exists.");
        }else{  
            library.addBook(book);
            System.out.println("Adding book with ID " + book.Id + " and title \"" + book.Title + "\".");
        }   
    }
}
