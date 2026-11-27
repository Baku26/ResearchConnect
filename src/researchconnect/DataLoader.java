package researchconnect;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class DataLoader {

	public ArrayList<StudentRecord> loadStudents() throws FileNotFoundException { // parses the Students.csv file

		ArrayList<StudentRecord> students = new ArrayList<StudentRecord>();

		try (Scanner scanner = new Scanner(new File("Students.csv"), "UTF-8")) {

			// Skip the column headings.
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {

				String line = scanner.nextLine();

				String[] attributes = line.split(",", -1);

				String studentID = attributes[0].trim();
				String fullName = attributes[1].trim();
				String major = attributes[2].trim();

				String[] nameParts = fullName.split("\\s+", 2);

				String firstName = nameParts[0];
				String lastName = nameParts.length > 1 ? nameParts[1] : "";

				StudentRecord student = new StudentRecord(studentID, firstName, lastName, major);

				students.add(student);

			}

		}

		return students;
	}

	public ArrayList<FacultyRecord> loadFaculty() throws FileNotFoundException { // parses the Faculty.csv file
																					// preparing for display

		ArrayList<FacultyRecord> faculty = new ArrayList<FacultyRecord>();

		try (Scanner scanner = new Scanner(new File("Faculty.csv"), "UTF-8")) {

			// Skip the column headings.
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {

				String line = scanner.nextLine();

				String[] attributes = line.split(",", -1);

				String facultyID = attributes[0].trim();
				String fullName = attributes[1].trim().substring(3).trim();
				String department = attributes[2].trim();

				String[] nameParts = fullName.split("\\s+", 2);

				String firstName = nameParts[0];
				String lastName = nameParts.length > 1 ? nameParts[1] : "";

				FacultyRecord professor = new FacultyRecord(facultyID, firstName, lastName, department);

				faculty.add(professor);
			}

		}
		return faculty;
	}

	public HashMap<String, String> loadInterests() throws FileNotFoundException {

		HashMap<String, String> interests = new HashMap<String, String>();

		try (Scanner scanner = new Scanner(new File("Research_Interests.csv"), "UTF-8")) {

			// This will skip the column headings.
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {

				String line = scanner.nextLine();

				String[] attributes = line.split(",", -1);

				String interestID = attributes[0].trim();
				String interestName = attributes[1].trim();

				interests.put(interestID, interestName);
			}
		}

		return interests;
	}

	public void loadStudentInterests(ArrayList<StudentRecord> students, HashMap<String, String> interests) throws FileNotFoundException {

		try (Scanner scanner = new Scanner(new File("Student_Interests.csv"), "UTF-8")) {

			// Skip the column headings.
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {

				String line = scanner.nextLine();
				String[] attributes = line.split(",", -1);

				String studentID = attributes[0].trim();
				String interestID = attributes[1].trim();

				String interestName = interests.get(interestID);

				if (interestName == null) {
					throw new IllegalArgumentException("Unknown interest ID: " + interestID);
				}

				for (StudentRecord student : students) {

					if (student.getStudentID().equals(studentID)) {

						student.getInterests().add(interestName);
						break;
					}
				}
			}
		}
	}

	public void loadFacultyInterests(ArrayList<FacultyRecord> faculty, HashMap<String, String> interests) throws FileNotFoundException {

		try (Scanner scanner = new Scanner(new File("Faculty_Interests.csv"), "UTF-8")) {

			// Skip the column headings.
			if (scanner.hasNextLine()) {
				scanner.nextLine();
			}

			while (scanner.hasNextLine()) {

				String line = scanner.nextLine();
				String[] attributes = line.split(",", -1);

				String facultyID = attributes[0].trim();
				String interestID = attributes[1].trim();

				String interestName = interests.get(interestID);

				if (interestName == null) {
					throw new IllegalArgumentException("Unknown interest ID: " + interestID);
				}

				for (FacultyRecord professor : faculty) {

					if (professor.getFacultyID().equals(facultyID)) {

						professor.getInterests().add(interestName);
						break;
					}
				}
			}
		}
	}

}