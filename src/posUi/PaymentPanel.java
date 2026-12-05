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
import javax.swing.event.AncestorListener;
import javax.swing.event.AncestorEvent;

public class PaymentPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField PaymentField;
	private JTextField AmountTenderField;

	/**
	 * Create the panel.
	 * @param theStore 
	 * @param currentFrame 
	 * @param currentSale 
	 */
	public PaymentPanel(JFrame currentFrame, JPanel parentPanel, Store theStore, Sale currentSale) {
		addAncestorListener(new AncestorListener() {
			public void ancestorAdded(AncestorEvent event) {
				 
			}
			public void ancestorMoved(AncestorEvent event) {
			}
			public void ancestorRemoved(AncestorEvent event) {
			}
		});
		setLayout(null);
		
		// Text Fields
		
		PaymentField = new JTextField(currentSale.calcTotal().toString());
		PaymentField.setBounds(32, 90, 130, 26);
		PaymentField.setColumns(10);
		add(PaymentField);
		PaymentField.setEditable(false);
	
		AmountTenderField = new JTextField(currentSale.calcAmtTendered().toString());
		AmountTenderField.setBounds(32, 140, 130, 26);
		AmountTenderField.setColumns(10);
		add(AmountTenderField);
		AmountTenderField.setEditable(false);
		
		// Buttons
		
		JButton btnCash = new JButton("Cash");
		btnCash.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new CashPaymentEntry(currentFrame, parentPanel, theStore, currentSale);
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
				currentFrame.getContentPane().removeAll();
				currentFrame.getContentPane().add(new CashPaymentEntry(currentFrame, theStore, currentSale));
				currentFrame.getContentPane().revalidate();	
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
		
		btnPaymentComp.setEnabled(false);
	}
}
