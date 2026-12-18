package model;

public class Book
{
	private int ID;
	private String title;
	private String author;


	public Book()
	{}

	public Book(String title, String author)
	{
		setTitle(title);
		setAuthor(author);
	}

	// Setters
	public boolean setID(int ID)
	{
		this.ID = ID;
		return (true);
	}
	public boolean setTitle(String title)
	{
		this.title = title;
		return (true);
	}
	public boolean setAuthor(String author)
	{
		this.author = author;
		return (true);
	}


	// Getters
	public int getID()
	{
		return(ID);
	}
	public String getTitle()
	{
		return(title);
	}
	public String getAuthor()
	{
		return(author);
	}
}
