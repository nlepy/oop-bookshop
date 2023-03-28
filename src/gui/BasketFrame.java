package gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import book.Book;
import user.Customer;

public class BasketFrame extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JLabel lblNewLabel;

	/**
	 * Create the frame.
	 */
	public BasketFrame(Customer user) {
		setType(Type.UTILITY);
		setTitle("Basket");
		setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 623, 414);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 587, 323);
		contentPane.add(scrollPane);

		String[] modelColumns = new String[] {
			    "Barcode", "Type", "Title", "Language", "Genre", "Release date", "Stock", "Price", "Length h/Pages", "Condition/Format"
			};
		DefaultTableModel model = new DefaultTableModel(modelColumns, 0);
		for (Book book : user.getBasket()) {
		    model.addRow(GuiUtils.getBookInfoForModel(book));
		}

		table = new JTable();
		scrollPane.setViewportView(table);
		table.setModel(model);

		btnNewButton = new JButton("Checkout");
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Checkout
				// check if basket is empty
				if (user.getBasket().isEmpty()) JOptionPane.showMessageDialog(contentPane, "Basket is empty", "Error", JOptionPane.ERROR_MESSAGE);
				// get confirmation
				else if (JOptionPane.showConfirmDialog(contentPane, "Are you sure you want to checkout?", "Are you sure?", JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION) {
					try {
						BigDecimal paidAmount = user.checkout();
						JOptionPane.showMessageDialog(contentPane, "Thank you for the purchase! £"+paidAmount+" paid and your remaining credit balance is £"+user.getBalance()+". Your delivery address is "+user.getAddress().toString()+".", "Order confirmed", JOptionPane.INFORMATION_MESSAGE);
						System.exit(0);
					}
					catch(Exception ex) {
						// catch any error e.g. out of stock
						if (ex.getMessage() == "Quantity cannot be negative") JOptionPane.showMessageDialog(contentPane, "Insufficient stock", "Error", JOptionPane.ERROR_MESSAGE);
						else JOptionPane.showMessageDialog(contentPane, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});
		btnNewButton.setBounds(508, 341, 89, 23);
		contentPane.add(btnNewButton);

		btnNewButton_1 = new JButton("Clear basket");
		btnNewButton_1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Clear basket
				if (JOptionPane.showConfirmDialog(contentPane, "Are you sure you want to clear the basket?", "Are you sure?", JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION) {
					user.clearBasket();
					JOptionPane.showMessageDialog(contentPane, "Basket cleared successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
					dispose();
				}
				// else do nothing
			}
		});
		btnNewButton_1.setBounds(389, 341, 109, 23);
		contentPane.add(btnNewButton_1);

		lblNewLabel = new JLabel("Balance: £"+user.getBalance());
		lblNewLabel.setBounds(10, 345, 151, 14);
		contentPane.add(lblNewLabel);
		table.setDefaultEditor(Object.class, null); // disallow editing for all columns

	}
}
