package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.RowFilter.ComparisonType;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import book.Book;
import main.BookshopManagementSystem;
import user.Customer;

public class CustomerFrame extends JFrame {

	private JPanel contentPane;

	private JTable table;
	private JTextField barcodeField;
	private JTextField hoursField;

	/**
	 * Create the frame.
	 */
	public CustomerFrame(Customer user, BookshopManagementSystem bms, JFrame loginWindow) {
		setResizable(false);
		setTitle("Bookshop: " + user.getUsername());

		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setBounds(100, 100, 957, 551);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Welcome, " + user.getSurname() + "!");
		lblNewLabel.setBounds(20, 11, 395, 14);
		contentPane.add(lblNewLabel);

		barcodeField = new JTextField();
		barcodeField.setBounds(74, 483, 130, 23);
		contentPane.add(barcodeField);
		barcodeField.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Barcode");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(10, 487, 54, 14);
		contentPane.add(lblNewLabel_1);

		JButton btnNewButton_1 = new JButton("View basket");
		btnNewButton_1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// view basket
				BasketFrame basketFrame = new BasketFrame(user);
				basketFrame.setVisible(true);
			}
		});

		JButton btnNewButton = new JButton("Add to basket");
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// add to basket
				int[] rows = table.getSelectedRows();
				if (rows.length == 0) {
					JOptionPane.showMessageDialog(contentPane, "Please select some books", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				for (int row: rows) {
					Object barcode = table.getValueAt(row, 0);
					user.addToBasket(bms.getStock().get(barcode));
				}
				JOptionPane.showMessageDialog(contentPane, rows.length + " books added to basket", "Success", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		btnNewButton.setBounds(695, 483, 115, 23);
		contentPane.add(btnNewButton);
		btnNewButton_1.setBounds(820, 483, 111, 23);
		contentPane.add(btnNewButton_1);

		JButton btnNewButton_3 = new JButton("Logout");
		btnNewButton_3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// pseudo logout
				loginWindow.setVisible(true);
				dispose();
			}
		});
		btnNewButton_3.setBounds(850, 7, 81, 23);
		contentPane.add(btnNewButton_3);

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

		// sort by price ascending
		TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
		sorter.setComparator(7, new Comparator<String>() {
		    @Override
		    public int compare(String s1, String s2) {
		        BigDecimal b1 = new BigDecimal(s1.substring(1)); // remove the "£" symbol and convert to BigDecimal
		        BigDecimal b2 = new BigDecimal(s2.substring(1));
		        return b2.compareTo(b1);
		    }
		});
		table.setRowSorter(sorter);
		List<RowSorter.SortKey> sortKeys = new ArrayList<>();
		sortKeys.add(new RowSorter.SortKey(7, SortOrder.ASCENDING));
		sorter.setSortKeys(sortKeys);
		sorter.sort();
		// Disable manual sorting
		for (int i = 0; i < table.getColumnCount(); i++) {
		    sorter.setSortable(i, false);
		}

		JButton btnNewButton_4 = new JButton("Filter");
		btnNewButton_4.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// search/filter audiobooks with listening length greater than a given number of hours
				String hours = hoursField.getText();
				if (hours.length() == 0) {
					sorter.setRowFilter(null);
				} 
				else {
					var greaterThanHoursFilter = RowFilter.numberFilter(ComparisonType.AFTER, Double.valueOf(hours), 8);
					var audiobookFilter = RowFilter.regexFilter("Audiobook", 1);
					sorter.setRowFilter(RowFilter.andFilter(Arrays.asList(greaterThanHoursFilter, audiobookFilter)));
				}
			}
		});

		JButton btnNewButton_2 = new JButton("Search");
		btnNewButton_2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// fast search/look-up for a given barcode
				String barcode = barcodeField.getText();
				if (barcode.length() == 0 || barcode.length() > 8) {
					sorter.setRowFilter(null);
				}
				else {
					sorter.setRowFilter(RowFilter.regexFilter(barcode, 0));
				}
			}
		});
		btnNewButton_2.setBounds(214, 483, 81, 23);
		contentPane.add(btnNewButton_2);
		btnNewButton_4.setBounds(533, 483, 89, 23);
		contentPane.add(btnNewButton_4);

		hoursField = new JTextField();
		hoursField.setBounds(412, 484, 111, 20);
		contentPane.add(hoursField);
		hoursField.setColumns(10);

		JLabel lblNewLabel_2 = new JLabel("Hours >");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_2.setBounds(356, 487, 46, 14);
		contentPane.add(lblNewLabel_2);
	}
}
