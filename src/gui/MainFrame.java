package gui;


import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

import main.BookshopManagementSystem;
import user.Admin;
import user.Customer;
import user.User;

public class MainFrame extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MainFrame() throws Exception {
		setType(Type.POPUP);
		setResizable(false);
		setTitle("Bookshop Login");
		BookshopManagementSystem bms = new BookshopManagementSystem();

		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setBounds(100, 100, 338, 82);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(bms.getUsers().keySet().toArray(new String[bms.getUsers().size()]));

		JComboBox comboBox = new JComboBox(model);
		comboBox.setBounds(86, 11, 106, 22);
		contentPane.add(comboBox);

		JLabel lblNewLabel = new JLabel("Select User");
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(10, 15, 66, 14);
		contentPane.add(lblNewLabel);

		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String selected = comboBox.getSelectedItem().toString();
				if (!bms.getUsers().containsKey(selected)) JOptionPane.showMessageDialog(contentPane, "Invalid user: \"" + comboBox.getSelectedItem().toString() + "\"", "Error", JOptionPane.ERROR_MESSAGE);
				else {
					User user = bms.getUsers().get(selected);
					switch (user.getClass().getSimpleName()) {
					case "Admin":
						// init admin frame
						AdminFrame newFrameA = new AdminFrame((Admin) user, bms, (JFrame) SwingUtilities.getWindowAncestor(btnNewButton));
						newFrameA.setVisible(true);
						setVisible(false);
						break;
					case "Customer":
						// init customer frame
						CustomerFrame newFrameC = new CustomerFrame((Customer) user, bms, (JFrame) SwingUtilities.getWindowAncestor(btnNewButton));
						newFrameC.setVisible(true);
						setVisible(false);
						break;
					}
				}
			}
		});
		btnNewButton.setBounds(227, 11, 89, 23);
		contentPane.add(btnNewButton);
	}
}
