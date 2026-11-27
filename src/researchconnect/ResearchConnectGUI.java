package researchconnect;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JLabel;
import javax.swing.ListSelectionModel;
import java.util.PriorityQueue;
import java.awt.Dimension;

public class ResearchConnectGUI extends JFrame {

	public ResearchConnectGUI(ArrayList<StudentRecord> students, ArrayList<FacultyRecord> faculty) {

		setTitle("ResearchConnect");
		setSize(1100, 700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		// Holds the Students and Faculty tabs.
		JTabbedPane tabs = new JTabbedPane();

		// Define the headings for the student table.
		String[] studentColumns = { "Student ID", "First Name", "Last Name", "Major", "Interests" };

		// The model holds the table's headings and data.
		// Zero means the table starts with no rows.
		DefaultTableModel studentModel = new DefaultTableModel(studentColumns, 0) {

			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		for (StudentRecord student : students) {

			studentModel.addRow(new Object[] { student.getStudentID(), student.getFirstName(), student.getLastName(),
					student.getMajor(), String.join(", ", student.getInterests()) });
		}

		JTable studentTable = new JTable(studentModel) {

			public String getToolTipText(java.awt.event.MouseEvent event) {

				int row = rowAtPoint(event.getPoint());
				int column = columnAtPoint(event.getPoint());

				if (row == -1 || column == -1) {
					return null;
				}

				Object value = getValueAt(row, column);

				return value == null ? null : value.toString();
			}
		};

		// Adds scrolling when the table becomes larger than its display area.
		JScrollPane studentScrollPane = new JScrollPane(studentTable);

		JPanel studentPanel = new JPanel(new BorderLayout());
		studentPanel.add(studentScrollPane, BorderLayout.CENTER);

		JLabel studentMatchLabel = new JLabel("Select a student to view recommended faculty.");

		String[] matchColumns = { "Rank", "Faculty ID", "Name", "Department", "Score", "Shared Interests" };

		DefaultTableModel studentMatchModel = new DefaultTableModel(matchColumns, 0) {
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		JTable studentMatchTable = new JTable(studentMatchModel) {

			public String getToolTipText(java.awt.event.MouseEvent event) {

				int row = rowAtPoint(event.getPoint());
				int column = columnAtPoint(event.getPoint());

				if (row == -1 || column == -1) {
					return null;
				}

				Object value = getValueAt(row, column);

				return value == null ? null : value.toString();
			}
		};

		JScrollPane studentMatchScrollPane = new JScrollPane(studentMatchTable);

		studentMatchScrollPane.setPreferredSize(new Dimension(1000, 160));

		// Holds the heading and recommendations table.
		JPanel studentResultsPanel = new JPanel(new BorderLayout());

		studentResultsPanel.add(studentMatchLabel, BorderLayout.NORTH);
		studentResultsPanel.add(studentMatchScrollPane, BorderLayout.CENTER);

		studentPanel.add(studentResultsPanel, BorderLayout.SOUTH);

		// Allow only one student to be selected at a time.
		studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		MatchingService matchingService = new MatchingService();

		studentTable.getSelectionModel().addListSelectionListener(event -> {

			if (!event.getValueIsAdjusting()) {

				int selectedRow = studentTable.getSelectedRow();

				if (selectedRow != -1) {

					int modelRow = studentTable.convertRowIndexToModel(selectedRow);

					StudentRecord selectedStudent = students.get(modelRow);

					studentMatchLabel.setText("Recommended faculty for " + selectedStudent.getFirstName() + " "
							+ selectedStudent.getLastName());

					// Clear the previous recommendations.
					studentMatchModel.setRowCount(0);

					PriorityQueue<MatchResult> matches = matchingService.findStudentMatches(selectedStudent, faculty);

					int rank = 1;

					while (!matches.isEmpty() && rank <= 5) {

						MatchResult result = matches.poll();

						FacultyRecord professor = result.getFaculty();

						studentMatchModel.addRow(new Object[] { rank, professor.getFacultyID(),
								professor.getFirstName() + " " + professor.getLastName(), professor.getDepartment(),
								result.getScore(), String.join(", ", result.getSharedInterests()) });

						rank++;
					}
				}
			}
		});

		// Define the headings for the faculty table.
		String[] facultyColumns = { "Faculty ID", "First Name", "Last Name", "Department", "Interests" };

		DefaultTableModel facultyModel = new DefaultTableModel(facultyColumns, 0) {

			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		JTable facultyTable = new JTable(facultyModel) {

			public String getToolTipText(java.awt.event.MouseEvent event) {

				int row = rowAtPoint(event.getPoint());
				int column = columnAtPoint(event.getPoint());

				if (row == -1 || column == -1) {
					return null;
				}

				Object value = getValueAt(row, column);

				return value == null ? null : value.toString();
			}
		};

		for (FacultyRecord professor : faculty) {

			facultyModel.addRow(new Object[] { professor.getFacultyID(), professor.getFirstName(),
					professor.getLastName(), professor.getDepartment(), String.join(", ", professor.getInterests()) });
		}

		JScrollPane facultyScrollPane = new JScrollPane(facultyTable);

		JPanel facultyPanel = new JPanel(new BorderLayout());
		facultyPanel.add(facultyScrollPane, BorderLayout.CENTER);

		JLabel facultyMatchLabel = new JLabel("Select a faculty member to view potential collaborators.");

		DefaultTableModel facultyMatchModel = new DefaultTableModel(matchColumns, 0) {

			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};

		JTable facultyMatchTable = new JTable(facultyMatchModel) {

			public String getToolTipText(java.awt.event.MouseEvent event) {

				int row = rowAtPoint(event.getPoint());
				int column = columnAtPoint(event.getPoint());

				if (row == -1 || column == -1) {
					return null;
				}

				Object value = getValueAt(row, column);

				return value == null ? null : value.toString();
			}
		};

		JScrollPane facultyMatchScrollPane = new JScrollPane(facultyMatchTable);

		facultyMatchScrollPane.setPreferredSize(new Dimension(1000, 160));

		JPanel facultyResultsPanel = new JPanel(new BorderLayout());

		facultyResultsPanel.add(facultyMatchLabel, BorderLayout.NORTH);

		facultyResultsPanel.add(facultyMatchScrollPane, BorderLayout.CENTER);

		facultyPanel.add(facultyResultsPanel, BorderLayout.SOUTH);

		facultyTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		facultyTable.getSelectionModel().addListSelectionListener(event -> {

			if (!event.getValueIsAdjusting()) {

				int selectedRow = facultyTable.getSelectedRow();

				if (selectedRow != -1) {

					int modelRow = facultyTable.convertRowIndexToModel(selectedRow);

					FacultyRecord selectedFaculty = faculty.get(modelRow);

					facultyMatchLabel.setText("Potential collaborators for " + selectedFaculty.getFirstName() + " "
							+ selectedFaculty.getLastName());

					// Clear the previous recommendations.
					facultyMatchModel.setRowCount(0);

					PriorityQueue<MatchResult> matches = matchingService.findFacultyMatches(selectedFaculty, faculty);

					int rank = 1;

					while (!matches.isEmpty() && rank <= 5) {

						MatchResult result = matches.poll();

						FacultyRecord professor = result.getFaculty();

						facultyMatchModel.addRow(new Object[] { rank, professor.getFacultyID(),
								professor.getFirstName() + " " + professor.getLastName(), professor.getDepartment(),
								result.getScore(), String.join(", ", result.getSharedInterests()) });

						rank++;
					}
				}
			}
		});

		// Add both pages to the tabbed pane.
		tabs.addTab("Students", studentPanel);
		tabs.addTab("Faculty", facultyPanel);

		// Place the tabbed pane inside the window.
		add(tabs);
	}
}