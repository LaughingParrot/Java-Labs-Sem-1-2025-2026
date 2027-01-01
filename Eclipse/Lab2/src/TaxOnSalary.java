import java.util.Scanner;

class TaxOnSalary {
	double salary;
	boolean isPANsubmitted;

	public TaxOnSalary(boolean isPANsubmitted) {
		this.isPANsubmitted = isPANsubmitted;
		this.salary = 1000.0;
	}

	public TaxOnSalary() {
		this.isPANsubmitted = false;
		this.salary = 0.0;
	}

	public double getSalary() {
		return salary;
	}

	public void inputSalary() {
		Scanner sc = new Scanner(System.in);
		this.salary = sc.nextDouble();
//		sc.close(); We can't close the input stream in between of program.
		// If input is required again there is no way to open the stream again.
	}

	public boolean isPANsubmitted() {
		return isPANsubmitted;
	}

	public double calculateTax() {
		if ((salary < 180000) && (isPANsubmitted == true))
			return 0;
		if ((salary < 180000) && (isPANsubmitted == false))
			return 0.05 * salary;
		if ((salary >= 180000) && (salary < 500000))
			return 0.1 * salary;
		if ((salary >= 500000) && (salary < 1000000))
			return 0.2 * salary;
		return 0.3 * salary;
	}
}
