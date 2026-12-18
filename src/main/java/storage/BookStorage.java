package storage;

import model.Book;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookStorage
{
	private final File file = new File("data/books.json");
	private final ObjectMapper mapper = new ObjectMapper();

	public List<Book> loadBooks() throws IOException
	{
		if (!file.exists() || file.length() == 0)
			return new ArrayList<>();

		return mapper.readValue(file, new TypeReference<List<Book>>() {});
	}

	public void saveBooks(List<Book> books) throws IOException
	{
		file.getParentFile().mkdirs();

		mapper.writerWithDefaultPrettyPrinter().writeValue(file, books);
	}
}
