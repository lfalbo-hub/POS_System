package posUi;

import javax.swing.JPanel;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;

import posPd.Item;
import posPd.Sale;
import posPd.SaleLineItem;
import posPd.Session;
import posPd.Store;

import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SaleEntryPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField itemField;
	private JTextField quantityField;
	private JTextField subTotalField;
	private JTextField taxField;
	private JTextField totalField;
	private JTextField tenderedField;
	private JTextField changeField;

	private DefaultListModel<SaleLineItem> itemlistmodel;
	private Sale currentSale = new Sale();
	private JLabel lblUpcError;	
	
	JCheckBox taxfreechckbx;
	Boolean hasError = false;
	JPanel parentPanel;
	
	/**
	 * Create the panel.
	 * @param startingCash 
	 * @param selectedRegister 
	 * @param selectedCashier 
	 */
	public SaleEntryPanel(JFrame currentFrame, Store theStore, Session newSession) {	
		setLayout(null);
		parentPanel = this;
		
		// List
		
		itemlistmodel = new DefaultListModel<SaleLineItem>();
		JList<SaleLineItem> Itemlist = new JList<SaleLineItem>(itemlistmodel);
		Itemlist.setBounds(18, 130, 311, 118);
		add(Itemlist);
		
		// Check Box
		
		taxfreechckbx = new JCheckBox("Tax Free");
		taxfreechckbx.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentSale.setTaxFree(taxfreechckbx.isSelected());
				
				subTotalField.setText(currentSale.calcSubTotal().toString());
				taxField.setText(currentSale.calcTax().toString());
				totalField.setText(currentSale.calcTotal().toString());	
			}
		});
		taxfreechckbx.setBounds(350, 56, 128, 23);
		add(taxfreechckbx);
		
		// Buttons
		
		JButton btnPayment = new JButton("Payment");
		btnPayment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!hasError) {
					currentFrame.getContentPane().removeAll();
					currentFrame.getContentPane().add(new PaymentPanel(currentFrame, parentPanel, theStore, currentSale));
					currentFrame.getContentPane().revalidate();
				}
			}
		});
		btnPayment.setBounds(28, 260, 117, 29);
		add(btnPayment);
		
		JButton btnCompleteSale = new JButton("Complete Sale");
		btnCompleteSale.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			}
		});
		btnCompleteSale.setBounds(182, 260, 117, 29);
		add(btnCompleteSale);
		
		JButton btnCancelSale = new JButton("Cancel Sale");
		btnCancelSale.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				currentSale = new Sale();
				
				itemlistmodel.clear();
				
				subTotalField.setText("");
				taxField.setText("");
				totalField.setText("");	
				itemField.setText("");
				quantityField.setText("");
				tenderedField.setText("");
				changeField.setText("");
				
				taxfreechckbx.setSelected(false);
				lblUpcError.setVisible(false);
				btnCompleteSale.setEnabled(false);
			}
		});
		btnCancelSale.setBounds(28, 298, 117, 29);
		add(btnCancelSale);
		
		JButton btnEndSession = new JButton("End Session");
		btnEndSession.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			}
		});
		btnEndSession.setBounds(182, 298, 117, 29);
		add(btnEndSession);
		
		// Text Fields
		
		itemField = new JTextField();
		itemField.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				hasError = false;
				Item errorItem;
				SaleLineItem newSale = new SaleLineItem();
				String quantity = quantityField.getText().trim();
				
				lblUpcError.setVisible(false);
				repaint();
				
				if(quantity.equals("")) {
					newSale.setQuantity("1");
				}
				else {
					newSale.setQuantity(quantityField.getText());
				}
				
				newSale.setSale(currentSale);
				errorItem = theStore.findItemForUPC(itemField.getText());
				
				if(errorItem != null) {
					newSale.setItem(theStore.findItemForUPC(itemField.getText()));
				}
				else {
					hasError = true;
					lblUpcError.setVisible(true);
				}
						
				if(hasError == true) {
					return;
				}
				
				currentSale.addSaleLineItem(newSale);	
				itemlistmodel.addElement(newSale);
				subTotalField.setText(currentSale.calcSubTotal().toString());
				taxField.setText(currentSale.calcTax().toString());
				totalField.setText(currentSale.calcTotal().toString());	
				
				itemField.setText("");
				quantityField.setText("");
			}
		});
		itemField.setBounds(62, 97, 130, 26);
		add(itemField);
		itemField.setColumns(10);
		
		quantityField = new JTextField();
		quantityField.setBounds(273, 97, 61, 26);
		add(quantityField);
		quantityField.setColumns(10);
		
		subTotalField = new JTextField();
		subTotalField.setBounds(408, 125, 70, 26);
		add(subTotalField);
		subTotalField.setColumns(10);
		
		taxField = new JTextField();
		taxField.setColumns(10);
		taxField.setBounds(408, 153, 70, 26);
		add(taxField);
		
		totalField = new JTextField();
		totalField.setColumns(10);
		totalField.setBounds(408, 185, 70, 26);
		add(totalField);
		
		tenderedField = new JTextField();
		tenderedField.setColumns(10);
		tenderedField.setBounds(408, 255, 70, 26);
		add(tenderedField);
		
		changeField = new JTextField();
		changeField.setColumns(10);
		changeField.setBounds(408, 283, 70, 26);
		add(changeField);
		
		// Labels
		
		JLabel lblCashier = new JLabel("Cashier : " + newSession.getCashier());
		lblCashier.setBounds(18, 17, 140, 16);
		add(lblCashier);
		
		JLabel lblRegister = new JLabel("Register : " + newSession.getRegister());
		lblRegister.setBounds(18, 38, 140, 16);
		add(lblRegister);
		
		JLabel lblSale = new JLabel("Sale");
		lblSale.setHorizontalAlignment(SwingConstants.CENTER);
		lblSale.setFont(new Font("Lucida Grande", Font.PLAIN, 15));
		lblSale.setBounds(182, 38, 61, 16);
		add(lblSale);
		
		JLabel lblNewLabel = new JLabel("Item : ");
		lblNewLabel.setBounds(18, 102, 61, 16);
		add(lblNewLabel);
		
		JLabel lblQuantity = new JLabel("Quantity : ");
		lblQuantity.setBounds(204, 102, 83, 16);
		add(lblQuantity);
		
		JLabel lblSubTotal = new JLabel("SubTotal :");
		lblSubTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblSubTotal.setBounds(327, 130, 77, 16);
		add(lblSubTotal);
		
		JLabel lblTax = new JLabel("Tax :");
		lblTax.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTax.setBounds(327, 158, 77, 16);
		add(lblTax);
		
		JLabel lblTotal = new JLabel("Total :");
		lblTotal.setHorizontalAlignment(SwingConstants.RIGHT);
		lblTotal.setBounds(327, 190, 77, 16);
		add(lblTotal);
		
		JLabel lblAmtTendered = new JLabel("Amt Tendered :");
		lblAmtTendered.setHorizontalAlignment(SwingConstants.RIGHT);
		lblAmtTendered.setBounds(300, 260, 104, 16);
		add(lblAmtTendered);
		
		JLabel lblChange = new JLabel("Change :");
		lblChange.setHorizontalAlignment(SwingConstants.RIGHT);
		lblChange.setBounds(327, 288, 77, 16);
		add(lblChange);
		
		lblUpcError = new JLabel("Error: Invalid UPC");
		lblUpcError.setForeground(new Color(255, 2, 0));
		lblUpcError.setBounds(74, 75, 152, 16);
		add(lblUpcError);
		
		lblUpcError.setVisible(false);
		btnEndSession.setEnabled(false);
		btnCompleteSale.setEnabled(false);
		
	}
}
