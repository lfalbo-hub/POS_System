package posUi;

import javax.swing.JFrame;
import javax.swing.JPanel;

import posPd.Sale;
import posPd.Store;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CashPaymentEntry extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField PaymentField;
	private JTextField AmountTenderField;
	private JTextField CashField;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 * @param parentPanel 
	 * @param currentSale 
	 */
	public CashPaymentEntry(JFrame currentFrame, JPanel parentPanel, Store theStore, Sale currentSale) {
		setLayout(null);
		
		// Text Fields
		
		PaymentField = new JTextField(currentSale.calcTotal().toString());
		PaymentField.setBounds(32, 90, 130, 26);
		add(PaymentField);
		PaymentField.setColumns(10);
	
		AmountTenderField = new JTextField(currentSale.calcAmtTendered().toString());
		AmountTenderField.setColumns(10);
		AmountTenderField.setBounds(32, 140, 130, 26);
		add(AmountTenderField);
		
		CashField = new JTextField();
		CashField.setColumns(10);
		CashField.setBounds(320, 115, 130, 26);
		add(CashField);
		
		// Buttons
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnCancel.setBounds(321, 153, 89, 23);
		add(btnCancel);
		
		JButton btnSave = new JButton("Save");
		btnSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new CashPaymentEntry(currentFrame, theStore, currentSale));
				currentFrame.getContentPane().revalidate();	
			}
		});
		btnSave.setBounds(207, 153, 89, 23);
		add(btnSave);
		
		JButton btnCash = new JButton("Cash");
		btnCash.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new CashPaymentEntry(currentFrame, theStore, currentSale));
				currentFrame.getContentPane().revalidate();	
			}
		});
		btnCash.setBounds(36, 174, 117, 29);
		add(btnCash);
		
		JButton btnCheck = new JButton("Check");
		btnCheck.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnCheck.setBounds(36, 212, 117, 29);
		add(btnCheck);
		
		JButton btnCredit = new JButton("Credit");
		btnCredit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnCredit.setBounds(36, 248, 117, 29);
		add(btnCredit);
		
		JButton btnPaymentComp = new JButton("Payment Complete");
		btnPaymentComp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnPaymentComp.setBounds(207, 230, 171, 29);
		add(btnPaymentComp);
		
		// Labels
		
		JLabel lblPayment = new JLabel("Payment");
		lblPayment.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		lblPayment.setBounds(189, 28, 71, 16);
		add(lblPayment);
		
		JLabel lblPaymentDue = new JLabel("Payment Due :");
		lblPaymentDue.setBounds(36, 70, 101, 16);
		add(lblPaymentDue);
		
		JLabel lblAmountTendered = new JLabel("Amount Tendered :");
		lblAmountTendered.setBounds(36, 120, 126, 16);
		add(lblAmountTendered);	
		
		JLabel lblEnterPayment = new JLabel("Enter Cash Payment");
		lblEnterPayment.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblEnterPayment.setBounds(227, 94, 130, 16);
		add(lblEnterPayment);
		
		JLabel lblCashTendered = new JLabel("Amount Tendered :");
		lblCashTendered.setBounds(201, 121, 156, 16);
		add(lblCashTendered);
		
	}
}
