package researchconnect;

import java.io.FileNotFoundException;
import javax.swing.SwingUtilities;
import java.util.ArrayList;
import java.util.HashMap;

public class ResearchConnect {

	public static void main(String[] args) {

		DataLoader loader = new DataLoader();

		// Load the students and faculty into the GUI
		try {
			ArrayList<StudentRecord> students = loader.loadStudents();
			ArrayList<FacultyRecord> faculty = loader.loadFaculty();

			HashMap<String, String> interests = loader.loadInterests();

			loader.loadStudentInterests(students, interests);
			loader.loadFacultyInterests(faculty, interests);

			SwingUtilities.invokeLater(() -> {
				ResearchConnectGUI gui = new ResearchConnectGUI(students, faculty);
				gui.setVisible(true);
			});
		} catch (FileNotFoundException e) {
			System.out.println("Could not find one or more files.");
		}
	} // end main
} // end class