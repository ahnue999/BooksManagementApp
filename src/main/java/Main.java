import storage.BookStorage;
import service.BookService;
import javax.swing.SwingUtilities;
import gui.MainWindow;

public class Main {

    public static void main(String[] args) throws Exception {

		BookStorage storage = new BookStorage();
        BookService service = new BookService(storage);

		SwingUtilities.invokeLater(() -> {
			MainWindow window = new MainWindow();
			window.setVisible(true);
		});
    }
}
