package com.codegnan.constructorchainingassignment;
import java.util.Scanner;
public class Loan {

	
		    private int loanId;
		    private String customerName;
		    private double loanAmount;
		    private String loanType;

		    // Default constructor (chaining to parameterized)
		    public Loan() {
		        this(0, "Not Assigned", 0.0, "NA");
		    }

		    // Parameterized constructor
		    public Loan(int loanId, String customerName, double loanAmount, String loanType) {
		        this.loanId = loanId;
		        this.customerName = customerName;
		        this.loanAmount = loanAmount;
		        this.loanType = loanType;
		    }

		    // Method to calculate total payable amount
		    public double calculateTotalPayable() {
		        double interestRate;
		        if (this.loanType.equalsIgnoreCase("Home")) {
		            interestRate = 8;
		        } else if (this.loanType.equalsIgnoreCase("Car")) {
		            interestRate = 9;
		        } else {
		            interestRate = 11; // Personal loan
		        }
		        return this.loanAmount + (this.loanAmount * interestRate / 100);
		    }

		    public void displayLoanDetails() {
		        System.out.println("Loan Details:");
		        System.out.println("Loan ID: " + this.loanId);
		        System.out.println("Customer Name: " + this.customerName);
		        System.out.println("Loan Amount: " + this.loanAmount);
		        System.out.println("Loan Type: " + this.loanType);
		        System.out.println("Total Payable: " + this.calculateTotalPayable());
		    }
		

		public class SafeBank {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int loanId = sc.nextInt();
		        String name = sc.next();
		        double amount = sc.nextDouble();
		        String type = sc.next();

		        Loan loan = new Loan(loanId, name, amount, type);
		        loan.displayLoanDetails();

		        sc.close();
		    }
		}


	

}
