package gui;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import book.Book;
import main.BookshopManagementSystem;
import user.Admin;

public class NewBookDialog extends JDialog {

	private final JPanel contentPanel = new JPanel();
	private JTextField barcodeField;
	private JTextField titleField;
	private JTextField stockField;
	private JTextField priceField;
	private JTextField pagesHoursField;

	/**
	 * Create the dialog.
	 */
	public NewBookDialog(Admin user, BookshopManagementSystem bms, DefaultTableModel tableModel) {
		setType(Type.UTILITY);
		setTitle("Add new book");
		setBounds(100, 100, 259, 365);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);

		JLabel lblBarcode = new JLabel("Barcode:");
		lblBarcode.setHorizontalAlignment(SwingConstants.LEFT);
		lblBarcode.setBounds(12, 11, 61, 14);
		contentPanel.add(lblBarcode);

		barcodeField = new JTextField();
		barcodeField.setBounds(76, 8, 155, 20);
		contentPanel.add(barcodeField);
		barcodeField.setColumns(10);

		JLabel lblType = new JLabel("Type:");
		lblType.setHorizontalAlignment(SwingConstants.LEFT);
		lblType.setBounds(10, 36, 63, 14);
		contentPanel.add(lblType);

		JLabel lblTitle = new JLabel("Title:");
		lblTitle.setHorizontalAlignment(SwingConstants.LEFT);
		lblTitle.setBounds(12, 64, 61, 14);
		contentPanel.add(lblTitle);

		titleField = new JTextField();
		titleField.setColumns(10);
		titleField.setBounds(76, 61, 155, 20);
		contentPanel.add(titleField);

		JLabel lblLanguage = new JLabel("Language:");
		lblLanguage.setHorizontalAlignment(SwingConstants.LEFT);
		lblLanguage.setBounds(12, 92, 61, 14);
		contentPanel.add(lblLanguage);

		JLabel lblGenre = new JLabel("Genre:");
		lblGenre.setHorizontalAlignment(SwingConstants.LEFT);
		lblGenre.setBounds(12, 120, 61, 14);
		contentPanel.add(lblGenre);

		JLabel lblReleaseDate = new JLabel("Release:");
		lblReleaseDate.setHorizontalAlignment(SwingConstants.LEFT);
		lblReleaseDate.setBounds(12, 148, 61, 14);
		contentPanel.add(lblReleaseDate);

		JSpinner spinner_dd = new JSpinner();
		spinner_dd.setModel(new SpinnerNumberModel(LocalDate.now().getDayOfMonth(), 1, 31, 1));
		spinner_dd.setBounds(76, 145, 44, 20);
		contentPanel.add(spinner_dd);
		JSpinner.NumberEditor editor_dd = new JSpinner.NumberEditor(spinner_dd, "00");
		DecimalFormat format_dd = editor_dd.getFormat();
		format_dd.setMinimumIntegerDigits(2);
		spinner_dd.setEditor(editor_dd);

		JSpinner spinner_MM = new JSpinner();
		spinner_MM.setModel(new SpinnerNumberModel(LocalDate.now().getMonthValue(), 1, 12, 1));
		spinner_MM.setBounds(123, 145, 44, 20);
		contentPanel.add(spinner_MM);
		JSpinner.NumberEditor editor_MM = new JSpinner.NumberEditor(spinner_MM, "00");
		DecimalFormat format_MM = editor_MM.getFormat();
		format_MM.setMinimumIntegerDigits(2);
		spinner_MM.setEditor(editor_MM);

		JSpinner spinner_yyyy = new JSpinner();
		spinner_yyyy.setModel(new SpinnerNumberModel(LocalDate.now().getYear(), null, LocalDate.now().getYear(), 1));
		spinner_yyyy.setBounds(170, 145, 61, 20);
		contentPanel.add(spinner_yyyy);
		JSpinner.NumberEditor editor_yyyy = new JSpinner.NumberEditor(spinner_yyyy, "0000");
		DecimalFormat format_yyyy = editor_yyyy.getFormat();
		format_yyyy.setMinimumIntegerDigits(4);
		spinner_yyyy.setEditor(editor_yyyy);


		JLabel lblStock = new JLabel("Stock:");
		lblStock.setHorizontalAlignment(SwingConstants.LEFT);
		lblStock.setBounds(12, 176, 61, 14);
		contentPanel.add(lblStock);

		stockField = new JTextField();
		stockField.setColumns(10);
		stockField.setBounds(76, 173, 155, 20);
		contentPanel.add(stockField);

		JLabel lblPrice = new JLabel("Price:");
		lblPrice.setHorizontalAlignment(SwingConstants.LEFT);
		lblPrice.setBounds(11, 202, 48, 17);
		contentPanel.add(lblPrice);

		JLabel lblNewLabel_1 = new JLabel("£");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.RIGHT);
		lblNewLabel_1.setBounds(55, 204, 18, 14);
		contentPanel.add(lblNewLabel_1);

		priceField = new JTextField();
		priceField.setColumns(10);
		priceField.setBounds(76, 201, 155, 20);
		contentPanel.add(priceField);

		JLabel lblPagesHours = new JLabel("Pages/Hours:");
		lblPagesHours.setHorizontalAlignment(SwingConstants.LEFT);
		lblPagesHours.setBounds(12, 232, 61, 14);
		contentPanel.add(lblPagesHours);

		pagesHoursField = new JTextField();
		pagesHoursField.setColumns(10);
		pagesHoursField.setBounds(76, 229, 155, 20);
		contentPanel.add(pagesHoursField);

		JLabel lblConditionFormat = new JLabel("Condition/Format:");
		lblConditionFormat.setHorizontalAlignment(SwingConstants.LEFT);
		lblConditionFormat.setBounds(12, 261, 61, 14);
		contentPanel.add(lblConditionFormat);

		JComboBox typeField = new JComboBox();
		typeField.setModel(new DefaultComboBoxModel(new String[] {"Paperback", "Ebook", "Audiobook"}));
		typeField.setBounds(76, 33, 155, 20);
		typeField.setSelectedItem(null);
		contentPanel.add(typeField);

		JComboBox langField = new JComboBox();
		langField.setBounds(76, 88, 155, 20);
		langField.setModel(new DefaultComboBoxModel(new String[] {"English", "French"}));
		langField.setSelectedItem(null);
		contentPanel.add(langField);

		JComboBox genreField = new JComboBox();
		genreField.setModel(new DefaultComboBoxModel(new String[] {"Politics", "Business", "Computer Science", "Biography"}));
		genreField.setBounds(76, 116, 155, 20);
		genreField.setSelectedItem(null);
		contentPanel.add(genreField);

		JComboBox conditionFormatField = new JComboBox();
		conditionFormatField.setBounds(76, 257, 155, 20);
		contentPanel.add(conditionFormatField);
		conditionFormatField.setModel(new DefaultComboBoxModel(new String[] {"Please select a book type"}));
		conditionFormatField.setSelectedItem(null);
		typeField.addActionListener(new ActionListener() {
		    @Override
			public void actionPerformed(ActionEvent e) {
		    	// change selectable conditions/formats
		        switch(typeField.getSelectedItem().toString()) {
		        case "Paperback":
		        	lblConditionFormat.setText("Condition:");
		        	lblPagesHours.setText("Pages:");
		        	conditionFormatField.setModel(new DefaultComboBoxModel(new String[] {"New","Used"}));
		        	conditionFormatField.setSelectedItem(null);
		        	return;
		        case "Ebook":
		        	lblConditionFormat.setText("Format:");
		        	lblPagesHours.setText("Pages:");
		        	conditionFormatField.setModel(new DefaultComboBoxModel(new String[] {"EPUB","MOBI","PDF"}));
		        	conditionFormatField.setSelectedItem(null);
		        	return;
		        case "Audiobook":
		        	lblConditionFormat.setText("Format:");
		        	lblPagesHours.setText("Hours:");
		        	conditionFormatField.setModel(new DefaultComboBoxModel(new String[] {"MP3","WMA","AAC"}));
		        	conditionFormatField.setSelectedItem(null);
		        	return;
		        default:
		        	lblConditionFormat.setText("Condition/Format:");
		        	lblPagesHours.setText("Pages/Hours:");
		        	conditionFormatField.setModel(new DefaultComboBoxModel(new String[] {}));
		        	conditionFormatField.setSelectedItem(null);
		        	return;
		        }
		    }
		});

		JButton submitButton = new JButton("Submit");
		submitButton.setBounds(12, 296, 219, 23);
		contentPanel.add(submitButton);

		submitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// add new book
				// TODO
				try {
					// add to bms and file
					user.addBook(barcodeField.getText(), String.valueOf(typeField.getSelectedItem()).toLowerCase(), titleField.getText(), Book.Lang.valueOf(((String) langField.getSelectedItem()).toUpperCase()),
							Book.Genre.fromString((String) genreField.getSelectedItem()),
							LocalDate.of((Integer) spinner_yyyy.getValue(), (Integer) spinner_MM.getValue(), (Integer) spinner_dd.getValue()),
							Integer.valueOf(stockField.getText()), new BigDecimal(priceField.getText()), pagesHoursField.getText(), (String) conditionFormatField.getSelectedItem(), bms);
					// add to table
					tableModel.addRow(GuiUtils.getBookInfoForModel(bms.getStock().get(barcodeField.getText())));
				}
				catch (Exception ex) {
					if (ex instanceof NullPointerException || stockField.getText().equals("") || priceField.getText().equals("") || pagesHoursField.getText().equals("")) JOptionPane.showMessageDialog(contentPanel, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
					else JOptionPane.showMessageDialog(contentPanel, ex, "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
	}
}
