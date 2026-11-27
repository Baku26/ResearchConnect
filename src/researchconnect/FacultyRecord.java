package researchconnect;

import java.util.ArrayList;

public class FacultyRecord {

	private String facultyID;
	private String firstName;
	private String lastName;
	private String department;
	private ArrayList<String> interests;

	public FacultyRecord(String facultyID, String firstName, String lastName, String department) {

		this.facultyID = facultyID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.department = department;

		interests = new ArrayList<String>();
	}

	// getters

	public String getFacultyID() {
		return facultyID;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getDepartment() {
		return department;
	}

	public ArrayList<String> getInterests() {
		return interests;
	}
}