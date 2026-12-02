package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import posPd.CashDrawer;
import posPd.Cashier;
import posPd.Register;
import posPd.Session;
import posPd.Store;

import javax.swing.JComboBox;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class LoginPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	
	private JPasswordField passwordField;
	private JTextField startingCashtextField;

	private DefaultComboBoxModel<Cashier> CashierListModel; 
	private DefaultComboBoxModel<Register> RegisterListModel;
	
	private JLabel lblCashierError;
	private JLabel lblRegisterError;
	private JLabel lblCashError;
	private JLabel lblErrorIncorrectPassword;
	
	/**
	 * Create the panel.
	 */
	public LoginPanel(JFrame currentFrame, Store theStore) {
		setLayout(null);
		
		JLabel Loginlbl = new JLabel("Login");
		Loginlbl.setHorizontalAlignment(SwingConstants.CENTER);
		Loginlbl.setBounds(185, 32, 61, 16);
		add(Loginlbl);
		
		JLabel lblCashierNumber = new JLabel("Cashier Number :");
		lblCashierNumber.setBounds(30, 125, 130, 15);
		add(lblCashierNumber);
		
		JLabel lblRegisterNumber = new JLabel("Register Number :");
		lblRegisterNumber.setBounds(30, 150, 130, 15);
		add(lblRegisterNumber);
		
		JLabel lblStartingCash = new JLabel("Starting Cash :");
		lblStartingCash.setBounds(30, 175, 130, 15);
		add(lblStartingCash);
		
		JLabel lblPassword = new JLabel("Password :");
		lblPassword.setBounds(30, 200, 130, 15);
		add(lblPassword);
		
		CashierListModel = new DefaultComboBoxModel<Cashier>();
		CashierListModel.addAll(theStore.getCashiers().values());
		JComboBox<Cashier> comboBoxCashierNumber = new JComboBox<Cashier>(CashierListModel);
		comboBoxCashierNumber.setBounds(150, 120, 130, 25);
		add(comboBoxCashierNumber);
		
		RegisterListModel = new DefaultComboBoxModel<Register>();
		RegisterListModel.addAll(theStore.getRegisters().values());
		JComboBox<Register> comboBoxRegisterNumber = new JComboBox<Register>(RegisterListModel);
		comboBoxRegisterNumber.setBounds(150, 145, 130, 25);
		add(comboBoxRegisterNumber);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(150, 194, 130, 25);
		add(passwordField);
		
		startingCashtextField = new JTextField();
		startingCashtextField.setBounds(150, 169, 130, 26);
		add(startingCashtextField);
		startingCashtextField.setColumns(10);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				boolean hasError = false;
				Cashier selectedCashier = null;
				Register selectedRegister = null;
				
				
				lblCashierError.setVisible(false);
				lblRegisterError.setVisible(false);
				lblCashError.setVisible(false);
				lblErrorIncorrectPassword.setVisible(false);
				repaint();
				
				System.out.println("Login Clicked");
				
				//Cashier Error Checking
				if(comboBoxCashierNumber.getSelectedItem() == null) {
					lblCashierError.setVisible(true);
					hasError = true;
				}
				
				//Register Error Checking
				if(comboBoxRegisterNumber.getSelectedItem() == null) {
					lblRegisterError.setVisible(true);
					hasError = true;
				}else {
					selectedRegister = comboBoxRegisterNumber.getItemAt(comboBoxRegisterNumber.getSelectedIndex());
				}
				
				//Cash Error Checking
				int startingCash = 0;
				String cashText = startingCashtextField.getText();
				if (cashText == null || cashText.trim().isEmpty()) {
					lblCashError.setVisible(true);
					hasError = true;
				} else {
					try {
						startingCash = Integer.parseInt(cashText.trim());
						if (startingCash <= 0) {
							lblCashError.setVisible(true);
							hasError = true;
						}
					} catch (NumberFormatException ex) {
						lblCashError.setVisible(true);
						hasError = true;
					}
				}
				
				//Password Checking
				char[] passwordChars = passwordField.getPassword();
				if (passwordChars == null || passwordChars.length == 0) {
					lblErrorIncorrectPassword.setVisible(true);
					hasError = true;
				} else if (comboBoxCashierNumber.getSelectedItem() != null) {
					selectedCashier = comboBoxCashierNumber.getItemAt(comboBoxCashierNumber.getSelectedIndex());
					if(selectedCashier != null) {
						String enteredPassword = new String(passwordChars);
						if (!selectedCashier.isAuthorized(enteredPassword)) {
							lblErrorIncorrectPassword.setVisible(true);
							hasError = true;
						}
						else {
						}
					}
				}
				
				if (passwordChars != null) {
					Arrays.fill(passwordChars, '\0');
				}
				
				if(hasError) {
					repaint();
					return;
				}
				
				System.out.println("Correct Password");
				
				Session newSession = new Session();
				
				
				newSession.setCashier(selectedCashier);
				selectedRegister.getCashDrawer().setCashAmount(new BigDecimal(startingCash));
				selectedRegister.setCashDrawer(selectedRegister.getCashDrawer());
				newSession.setRegister(selectedRegister);
				newSession.setStartDateTime(LocalDateTime.now());
				
				theStore.addSession(newSession);
				selectedCashier.addSession(newSession);
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new SaleEntryPanel(currentFrame, theStore, newSession));
				currentFrame.getContentPane().revalidate();	
				currentFrame.getContentPane().repaint();
						
			}
		});
		btnLogin.setBounds(87, 243, 117, 29);
		add(btnLogin);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("Login Canceled");
				
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new PosHomePanel(currentFrame, theStore));
				currentFrame.getContentPane().revalidate();	
				currentFrame.getContentPane().repaint();
			}
		});
		btnCancel.setBounds(248, 243, 117, 29);
		add(btnCancel);
		
		lblCashierError = new JLabel("Error: Must Select");
		lblCashierError.setForeground(new Color(255, 2, 0));
		lblCashierError.setBounds(292, 124, 136, 16);
		add(lblCashierError);
		
		lblRegisterError = new JLabel("Error: Select Register");
		lblRegisterError.setForeground(new Color(255, 2, 0));
		lblRegisterError.setBounds(292, 149, 136, 16);
		add(lblRegisterError);
		
		lblCashError = new JLabel("Error: Invalid (#>0)");
		lblCashError.setForeground(new Color(255, 2, 0));
		lblCashError.setBounds(292, 174, 136, 16);
		add(lblCashError);
		
		lblErrorIncorrectPassword = new JLabel("Error: Wrong Password");
		lblErrorIncorrectPassword.setForeground(new Color(255, 2, 0));
		lblErrorIncorrectPassword.setBounds(292, 199, 152, 16);
		add(lblErrorIncorrectPassword);

		lblCashierError.setVisible(false);
		lblRegisterError.setVisible(false);
		lblCashError.setVisible(false);
		lblErrorIncorrectPassword.setVisible(false);
	}
}
