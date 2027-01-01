import java.util.Map;
import java.util.TreeMap;

public class EmployeeSalaryMap {
	public static void main(String[] args) {
// Step 1: Create a TreeMap to store employee names and salaries
//map entries
		TreeMap<String, Integer> employeeSalaries=new TreeMap<>();
		employeeSalaries.put("John", 50000);
		employeeSalaries.put("Alice", 60000);
		employeeSalaries.put("Bob", 55000);
		employeeSalaries.put("David", 65000);
		employeeSalaries.put("Eve", 70000);
		System.out.println("Sorted Employees "+employeeSalaries.keySet());
// Step 2: Print all employees in sorted order
		employeeSalaries.compute("John",(m,n)->n+5000);
		Map.Entry<String, Integer> max=null,min=null;
		for(Map.Entry<String, Integer> map:employeeSalaries.entrySet()) {
			if(max==null||map.getValue()>max.getValue()) max=map;
			if(min==null||map.getValue()<min.getValue()) min=map;
		}
		System.out.println("max: "+max.getKey()+" "+max.getValue());
		System.out.println("max: "+min.getKey()+" "+min.getValue());
		System.out.println("Michael "+employeeSalaries.containsKey("Michael"));
		employeeSalaries.remove("Bob");
		System.out.println(employeeSalaries);
// Step 3: Increase John's salary by 5000
// Step 4: Find the employee with the highest and lowest salary
// Step 5: Check if "Michael" exists in the map;
// Step 6: Remove an employee (e.g., "Bob")
	}
}