class Name {
private String fname; // First Name
private String mname; // Middle Name
private String lname; // Last Name
// TODO: Provide accessor methods as per the given specification
// TODO: Provide implementation for getName() method as per the specification

Name(String name) {
	
/*
* TODO: Complete the constructor by extracting the values
* of three name fields. Note that name value may be either
* comma separated or semicolon separated
*/
}
public Name(String string) {
	this.fname = fname;
	this.mname = mname;
	this.lname = lname;
}
} // End of class Name

class Student {
	private Name name; // name attribute of student
	private int age;// age attribute of student
	/*
	 * TODO: Complete the Student class by adding proper constructor, accessor
	 * methods and by adding any other methods which are required as per
	 * specification
	 */
// Write Your Code From Here
}// End of Student class

class StudentList {
	public static Student[] list = new Student[10]; // list of students
	public static int count = 0; // count of students added in the list

	public static void addStudent(Student std) {
		if (count >= 20)
			return; // if count is already 20 or more, then return
// TODO: Add student std to list if count is less than 20
	}

	public static Student[] getStudentsWithAge(int age) {
		/*
		 * TODO: This method returns an array of all the students whose age is equal to
		 * age parameter passed to this method. If no such student is found then it
		 * returns null.
		 */
	}

	public static Student[] getStudentsWithLastName(String lastName) {
		/*
		 * TODO: This method returns an array of all the students whose last name
		 * attribute value matches with lastName parameter of this method. If no such
		 * student is found then it returns null.
		 */
	}

	public static Student[] getStudentsInRange(int minAge, int maxAge) {
		/*
		 * TODO: This method returns an array of all the students whose age falls
		 * between minAge and maxAge (both parameters inclusive).
		 */
	}
}// End of class StudentList

import java.io.*;

class Test {
	public static Student readStudent() throws IOException {
		/*
		 * TODO: This method reads the student details from the user and returns the
		 * Student instance. Values to be read from System.in are: 1. First name of
		 * Student, 2. Middle name of student,3. Last name of Student, 4. Name format (1
		 * for comma(,) separated and 2 for semicolon separated), 5. age of student
		 */
	} // End of readStudent() Method

	public static void main(String args[]) throws IOException {
		/*
		 * TODO: 1. Write java code for reading details of 10 students and add them in
		 * the static list ofStudentListclass.
		 *
		 * 2. Write java code for displaying the all the students with age 20 from
		 * static list field of StudentList class
		 *
		 * 3. Write java code for displaying the student details for all students having
		 * last name “Sharma” from static list of StudentList class
		 *
		 * 4. Write java code for displaying all the students whose age falls in the
		 * range minAge = 16 and maxAge = 20 from static list of StudentList class
		 */
	}// End of main() Method
}// End of Test class
