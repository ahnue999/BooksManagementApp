package gui;

import model.Book;
import service.BookService;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.*;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;

public class MainWindow extends JFrame
{
	private final BookService service;

	private final DefaultTableModel tableModel;
	private final JTable table;
	private final JTextField searchField;
	private final TableRowSorter<DefaultTableModel> sorter;

	public MainWindow(BookService service)
	{
		this.service = service;

		setTitle("Book Archive Management System");
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10, 10));

		JLabel title = new JLabel("Book Archive Management");
		title.setFont(new Font("Arial", Font.BOLD, 24));

		JPanel header = new JPanel(new BorderLayout(10, 10));
		header.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
		header.add(title, BorderLayout.NORTH);

		searchField = new JTextField(20);
		searchField.setToolTipText("Search by title or author");

		JButton addButton = new JButton("Add Book");

		JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
		searchPanel.add(searchField, BorderLayout.CENTER);
		searchPanel.add(addButton, BorderLayout.EAST);

		header.add(searchPanel, BorderLayout.SOUTH);
		add(header, BorderLayout.NORTH);

		tableModel = new DefaultTableModel(new String[]{"ID", "Title", "Author"}, 0)
		{
			@Override
			public boolean isCellEditable(int row, int column)
			{
				return false;
			}
		};

		table = new JTable(tableModel);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setRowHeight(28);

		sorter = new TableRowSorter<>(tableModel);
		table.setRowSorter(sorter);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
		add(scrollPane, BorderLayout.CENTER);

		JButton editButton = new JButton("Edit Selected");
		JButton deleteButton = new JButton("Delete Selected");

		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
		buttonPanel.add(editButton);
		buttonPanel.add(deleteButton);
		add(buttonPanel, BorderLayout.SOUTH);

		// FIX: each button gets its own action
		addButton.addActionListener(e -> addBook());
		editButton.addActionListener(e -> editBook());
		deleteButton.addActionListener(e -> deleteBook());

		searchField.getDocument().addDocumentListener(new DocumentListener()
		{
			private void filter()
			{
				String text = searchField.getText().trim();
				if (text.isEmpty())
				{
					sorter.setRowFilter(null);
				}
				else
				{
					// FIX: "(?i)" is the correct case-insensitive flag
					sorter.setRowFilter(
							RowFilter.regexFilter("(?i)" + Pattern.quote(text), 1, 2));
				}
			}

			@Override
			public void insertUpdate(DocumentEvent e)
			{
				filter();
			}

			@Override
			public void removeUpdate(DocumentEvent e)
			{
				filter();
			}

			@Override
			public void changedUpdate(DocumentEvent e)
			{
				filter();
			}
		});

		refreshTable();
	}

	private void refreshTable()
	{
		tableModel.setRowCount(0);

		List<Book> books = service.getAllBooks();

		for (Book book : books)
		{
			tableModel.addRow(new Object[]{
				book.getID(), book.getTitle(), book.getAuthor()
			});
		}
	}

	private String[] showBookDialog(Book book)
	{
		JTextField titleField = new JTextField(20);
		JTextField authorField = new JTextField(20);

		if (book != null)
		{
			titleField.setText(book.getTitle());
			authorField.setText(book.getAuthor());
		}

		// FIX: JPanel and JLabel capitalization
		JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));

		panel.add(new JLabel("Book title:"));
		panel.add(titleField);

		panel.add(new JLabel("Author:"));
		panel.add(authorField);

		int result = JOptionPane.showConfirmDialog(
				this,
				panel,
				book == null ? "Add Book" : "Edit Book",
				JOptionPane.OK_CANCEL_OPTION,
				JOptionPane.PLAIN_MESSAGE
				);

		if (result != JOptionPane.OK_OPTION)
			return null;

		String title = titleField.getText().trim();
		String author = authorField.getText().trim();

		if (title.isEmpty() || author.isEmpty())
		{
			JOptionPane.showMessageDialog(
					this,
					"Title and author cannot be empty.",
					"Invalid Input",
					JOptionPane.WARNING_MESSAGE
					);
			return null;
		}

		return new String[]{title, author};
	}

	private void addBook()
	{
		String[] data = showBookDialog(null);

		if (data == null)
			return;

		try
		{
			service.addBook(data[0], data[1]);
			refreshTable();
		}
		catch (IOException ex)
		{
			showError(ex);
		}
	}

	private void editBook()
	{
		int selectedRow = table.getSelectedRow();

		if (selectedRow == -1)
		{
			JOptionPane.showMessageDialog(this, "Please select a book first.");
			return;
		}

		int modelRow = table.convertRowIndexToModel(selectedRow);
		int id = (int) tableModel.getValueAt(modelRow, 0);

		Book selectedBook = service.getAllBooks()
				.stream()
				.filter(book -> book.getID() == id)
				.findFirst()
				.orElse(null);

		if (selectedBook == null)
			return;

		String[] data = showBookDialog(selectedBook);

		if (data == null)
			return;

		try
		{
			service.updateBook(id, data[0], data[1]);
			refreshTable();
		}
		catch (IOException ex)
		{
			showError(ex);
		}
	}

	private void deleteBook()
	{
		int selectedRow = table.getSelectedRow();

		if (selectedRow == -1)
		{
			JOptionPane.showMessageDialog(this, "Please select a book first.");
			return;
		}

		int modelRow = table.convertRowIndexToModel(selectedRow);
		int id = (int) tableModel.getValueAt(modelRow, 0);

		int confirm = JOptionPane.showConfirmDialog(
				this,
				"Are you sure you want to delete this book?",
				"Confirm Deletion",
				JOptionPane.YES_NO_OPTION);

		if (confirm != JOptionPane.YES_OPTION)
			return;

		try
		{
			service.deleteBook(id);
			refreshTable();
		}
		catch (IOException ex)
		{
			showError(ex);
		}
	}

	private void showError(Exception ex)
	{
		JOptionPane.showMessageDialog(
				this,
				"Something went wrong:\n" + ex.getMessage(),
				"Error",
				JOptionPane.ERROR_MESSAGE
				);
	}
}
