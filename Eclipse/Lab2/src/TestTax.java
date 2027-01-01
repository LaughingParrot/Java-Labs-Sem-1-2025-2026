import java.io.*;

class TestTax {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.println("Enter whether you have submitted pan card? (true/false)");
		boolean isPANsubmitted = Boolean.parseBoolean(br.readLine());
		TaxOnSalary tax1 = new TaxOnSalary();
		TaxOnSalary tax2 = new TaxOnSalary(isPANsubmitted);
		System.out.println("Enter the salary for PAN card not submitted scenario");
		tax1.inputSalary();
		System.out.println("Enter the salary for the given early PAN card scenario");
		tax2.inputSalary();
		System.out.println("So for the given instances is following below");
		System.out.println("Scenario 1");
		System.out.println("Salary: " + tax1.salary + "\nPAN submission status: " + tax1.isPANsubmitted
				+ "\nCalculated tax: " + tax1.calculateTax());
		System.out.println("Scenario 2");
		System.out.println("Salary: " + tax2.salary + "\nPAN submission status: " + tax2.isPANsubmitted
				+ "\nCalculated tax: " + tax2.calculateTax());
		br.close();
	}

}
