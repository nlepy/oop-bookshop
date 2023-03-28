package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import book.Book;
import main.BookshopManagementSystem;
import user.Admin;

public class AdminFrame extends JFrame {

	private JPanel contentPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public AdminFrame(Admin user, BookshopManagementSystem bms, JFrame loginWindow) {
		setResizable(false);
		setTitle("Admin");
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setBounds(100, 100, 957, 551);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 36, 921, 436);
		contentPane.add(scrollPane);

		String[] modelColumns = new String[] {
			    "Barcode", "Type", "Title", "Language", "Genre", "Release date", "Stock", "Price", "Length h/Pages", "Condition/Format"
			};
		DefaultTableModel model = new DefaultTableModel(modelColumns, 0);
		for (Entry<String, Book> entry : bms.getStock().entrySet()) {
		    model.addRow(GuiUtils.getBookInfoForModel(entry.getValue()));
		}

		table = new JTable();
		table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		scrollPane.setViewportView(table);
		table.setModel(model);
		table.setDefaultEditor(Object.class, null); // disallow editing for all columns

		// sort by quantities ascending
		TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(6, new Comparator<Integer>() {
		    @Override
		    public int compare(Integer i1, Integer i2) {
		        return i2.compareTo(i1);
		    }
		});
		table.setRowSorter(sorter);

		JLabel lblNewLabel = new JLabel("Welcome, Admin.");
		lblNewLabel.setBounds(20, 11, 395, 14);
		contentPane.add(lblNewLabel);

		JButton btnNewButton = new JButton("Logout");
		btnNewButton.setBounds(850, 7, 81, 23);
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// pseudo logout
				loginWindow.setVisible(true);
				dispose();
			}
		});
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("New book");
		btnNewButton_1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Open new book menu
				NewBookDialog dialog = new NewBookDialog(user, bms, model);
				dialog.setVisible(true);
				// sort to refresh table
				sorter.sort();
			}
		});
		btnNewButton_1.setBounds(10, 484, 90, 23);
		contentPane.add(btnNewButton_1);

		List<RowSorter.SortKey> sortKeys = new ArrayList<>();
		sortKeys.add(new RowSorter.SortKey(6, SortOrder.ASCENDING));
		sorter.setSortKeys(sortKeys);
		sorter.sort();
		// Disable manual sorting
		for (int i = 0; i < table.getColumnCount(); i++) {
		    sorter.setSortable(i, false);
		}
	}
}
