package researchconnect;

import java.util.ArrayList;

public class StudentRecord {

	private String studentID;
	private String firstName;
	private String lastName;
	private String major;
	private ArrayList<String> interests;

	public StudentRecord(String studentID, String firstName, String lastName, String major) {

		this.studentID = studentID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.major = major;

		interests = new ArrayList<String>();
	}

	// getters

	public String getStudentID() {
		return studentID;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getMajor() {
		return major;
	}

	public ArrayList<String> getInterests() {
		return interests;
	}
}