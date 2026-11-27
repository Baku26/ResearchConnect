package researchconnect;

import java.util.ArrayList;

public class MatchResult {

	private FacultyRecord faculty;
	private int score;
	private ArrayList<String> sharedInterests;

	public MatchResult(FacultyRecord faculty, ArrayList<String> sharedInterests) {

		this.faculty = faculty;
		this.sharedInterests = sharedInterests;
		this.score = sharedInterests.size();
	}

	public FacultyRecord getFaculty() {
		return faculty;
	}

	public int getScore() {
		return score;
	}

	public ArrayList<String> getSharedInterests() {
		return sharedInterests;
	}
}