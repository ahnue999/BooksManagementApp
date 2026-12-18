package service;

import model.Book;
import storage.BookStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookService
{
	private ArrayList<Book> books;
	private int nextID = 1;

	private final BookStorage storage;

	public BookService(BookStorage storage) throws IOException
	{
		this.storage = storage;
		this.books = new ArrayList<>(storage.loadBooks());
		this.nextID = books.stream().mapToInt(Book::getID).max().orElse(0) + 1;
	}


	public Book addBook(String title, String author) throws IOException
	{
		Book tmp = new Book(title, author);
		tmp.setID(nextID++);
		books.add(tmp);
		storage.saveBooks(books);
		return(tmp);
	}

	public boolean deleteBook(int ID) throws IOException
	{
		boolean removed = books.removeIf(book -> book.getID() == ID);
		if (removed)
			storage.saveBooks(books);
		return removed;
	}

	public boolean updateBook(int ID, String title, String author) throws IOException
	{
		for (Book book : books)
		{
			if (book.getID() == ID)
			{
				book.setTitle(title);
				book.setAuthor(author);

				storage.saveBooks(books);
				return true;
			}
		}
		return false;
	}

	public ArrayList<Book> getAllBooks()
	{
		return new ArrayList<>(books);
	}
}
