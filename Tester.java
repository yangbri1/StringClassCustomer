package StringClass1_Discount;
// import 'Scanner' class from 'java.util' package to intake user istream
import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        // generate 'Scanner' obj to hold stream from console
        Scanner scanner = new Scanner(System.in);
        // create instances of 'Customer' class aka objects
		Customer customer1 = new Customer();  //regular
		Customer customer2 = new Customer(); //privileged

        // indefinitely prompt user for input
        while (true) { 
            // prompt user for input & assign detected Line to 'input' String variable
            // String input1 = scanner.nextLine();
            // String input2 = scanner.nextLine();
            String input = scanner.nextLine();
            
            // invoke 'findDiscountAndName()' method for each customer obj
            // customer1.findDiscountAndName(input1);
            // customer2.findDiscountAndName(input2);
            
            // if 'input' starts w/ 'regular' ...
            if(input.toLowerCase().startsWith("regular")){
                // ... invoke 'findDiscountAndName()' method for 'customer1' obj
                customer1.findDiscountAndName(input);
                // output results in given format
                System.out.printf("Hi %s! %d%% discount is applicable for you\n", customer1.getCustomerName(), customer1.getApplicableDiscount());
            }
            // if 'input' starts w/ 'privileged' ...
            else if(input.toLowerCase().startsWith("privileged")){
                // ... invoke 'findDiscountAndName()' method for 'customer2' obj
                customer2.findDiscountAndName(input);
                // output results in given format
                System.out.printf("Hi %s! %d%% discount is applicable for you\n", customer2.getCustomerName(), customer2.getApplicableDiscount());
            }
            // otw if 'input' is neither 'regular' nor 'privileged' ...
            else{
                System.out.println("Invalid input, please provide input in 'CustomerType:CustomerName' format");
                // terminate loop
                break;
            }

            // System.out.printf("Hi %s! %d% discount is applicable for you", inputAry[0], inputAry[1]);
            // output results in wanted format 
            // System.out.printf("Hi %s! %d%% discount is applicable for you\n", customer1.getCustomerName(), customer1.getApplicableDiscount());
            // System.out.printf("Hi %s! %d%% discount is applicable for you\n", customer2.getCustomerName(), customer2.getApplicableDiscount());
        }
        
        // .close() 'Scanner' obj & flush stream as a preventative measure against possible memory leaks
        scanner.close();
    }
}
