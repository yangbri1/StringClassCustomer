package StringClass1_Discount;

public class Customer {
    private String customerName;
	private int applicableDiscount;
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getApplicableDiscount() {
		return applicableDiscount;
	}
	public void setApplicableDiscount(int applicableDiscount) {
		this.applicableDiscount = applicableDiscount;
	}
	
	public void findDiscountAndName(String inputString) {
	    // use String .trim() method to strips excess whitespaces from beginning & end of String
	    String inputNoSpace = inputString.trim();
	    // utilize String .split() method to divide 'inputString' by ":" delimiter
		String[] inputAry = inputString.split(":");
		
		//write the solution as mentioned 
		System.out.printf("Hi %s! %d% discount is applicable for you", inputAry[0], inputAry[1]);
	}
}
