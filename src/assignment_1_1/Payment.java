package assignment_1_1;

import java.util.ArrayList;

public class Payment {
	//Instance Variable
	private double cost;
	private boolean hasVoucher;
	private double finalPrice;
	private String paymentMethod;
	
	// Setter
	public double getCost() {
		return cost;
	}
	public boolean getHasVoucher() {
		return hasVoucher;
	}
	public double getFinalPrice() {
		return finalPrice;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	
	// Mutator
	public void setCost(double cost) {
		this.cost = cost;
	}
	public void setHasVoucher(boolean hasVoucher) {
		this.hasVoucher = hasVoucher;
	}
	public void setFinalPrice(double finalPrice) {
		this.finalPrice = finalPrice;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	
	// Constructor 
	public Payment(double cost, boolean hasVoucher,String paymentMethod) {
		this.cost = cost;
		this.hasVoucher = hasVoucher;
		this.finalPrice = 0.00;
		this.paymentMethod = paymentMethod;
	}
	public Payment() {
		this(0.0,false,null);
	}
	
	// Check if provided voucher code matches expected code
	public boolean matchVoucherCode(String code,String voucherCode) {
		return code.equals(voucherCode);
	}
	
	// compute the price (if has voucher -10%)
	public double computeCost(ArrayList<Service> serv) {
		double total_cost  = 0.0;
		
		for (int i = 0; i < serv.size(); i++) 
			if (serv.get(i).getChoosen())
				total_cost += serv.get(i).getPrice();
		
		// Apply 10% discount if voucher is used
		if(getHasVoucher()) 
			total_cost *= 0.9;
		return total_cost;
	}

}