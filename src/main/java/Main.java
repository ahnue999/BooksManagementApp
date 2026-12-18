//import model.Book;
import storage.BookStorage;
import service.BookService;

public class Main {

    public static void main(String[] args) throws Exception {

		BookStorage storage = new BookStorage();
        BookService service = new BookService(storage);

    }
}
