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
	    // utilize String .split() method to divide 'inputNoSpace' by ":" delimiter
		String[] inputAry = inputNoSpace.split(":");
		// initialize variables to hold respective customer values
        String customerCategory = inputAry[0].trim();
        String customerName = inputAry[1].trim();
        // assign setter methods w/ customer values
        setCustomerName(customerName);

        // if it is a "regular" customer, assign 'setApplicableDiscount()' setter method w/ 10%
        if(customerCategory.equalsIgnoreCase("regular")){
            setApplicableDiscount(10);
        }
        // otw if it is a "privileged" customer, assign 'setApplicableDiscount()' setter method w/ 20%
        else if(customerCategory.equalsIgnoreCase("privileged")){
            setApplicableDiscount(20);
        }
		//write the solution as mentioned 
		// System.out.printf("Hi %s! %d% discount is applicable for you", inputAry[0], inputAry[1]);
	}
}
