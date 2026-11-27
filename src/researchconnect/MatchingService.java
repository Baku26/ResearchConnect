package researchconnect;

import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Comparator;

public class MatchingService {

	public MatchResult matchStudentToFaculty(StudentRecord student, FacultyRecord faculty) {

		ArrayList<String> sharedInterests = new ArrayList<String>();

		for (String interest : student.getInterests()) {

			if (faculty.getInterests().contains(interest) && !sharedInterests.contains(interest)) {

				sharedInterests.add(interest);
			}
		}

		return new MatchResult(faculty, sharedInterests);
	}

	public PriorityQueue<MatchResult> findStudentMatches(StudentRecord student, ArrayList<FacultyRecord> faculty) {

		Comparator<MatchResult> ranking = Comparator.comparingInt(MatchResult::getScore).reversed()
				.thenComparing(result -> result.getFaculty().getFacultyID());

		PriorityQueue<MatchResult> matches = new PriorityQueue<MatchResult>(ranking);

		for (FacultyRecord professor : faculty) {

			MatchResult result = matchStudentToFaculty(student, professor);

			if (result.getScore() > 0) {
				matches.offer(result);
			}
		}

		return matches;
	}
	
	public MatchResult matchFacultyToFaculty(
	        FacultyRecord selectedFaculty, FacultyRecord candidate) {

	    ArrayList<String> sharedInterests = new ArrayList<String>();

	    for (String interest : selectedFaculty.getInterests()) {

	        if (candidate.getInterests().contains(interest)
	                && !sharedInterests.contains(interest)) {

	            sharedInterests.add(interest);
	        }
	    }

	    return new MatchResult(candidate, sharedInterests);
	}

	public PriorityQueue<MatchResult> findFacultyMatches(
	        FacultyRecord selectedFaculty,
	        ArrayList<FacultyRecord> faculty) {

	    Comparator<MatchResult> ranking =
	            Comparator.comparingInt(MatchResult::getScore)
	                    .reversed()
	                    .thenComparing(
	                            result -> result.getFaculty().getFacultyID());

	    PriorityQueue<MatchResult> matches =
	            new PriorityQueue<MatchResult>(ranking);

	    for (FacultyRecord candidate : faculty) {

	        // Skip the selected faculty member.
	        if (candidate.getFacultyID().equals(
	                selectedFaculty.getFacultyID())) {
	            continue;
	        }

	        MatchResult result =
	                matchFacultyToFaculty(selectedFaculty, candidate);

	        if (result.getScore() > 0) {
	            matches.offer(result);
	        }
	    }

	    return matches;
	}
	
}