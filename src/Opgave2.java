public class Opgave2 {
	int assignmentPoints;
	int examPoints;
	int projectPoints;

	void main(){
		addPoints(25, "assignmentPoints");
		addPoints(40, "examPoints");
		addPoints(30, "projectPoints");
		printTotal();

	}

//	void addAssignmentPoints(int points){
//		assignmentPoints += points;
//	}
//
//	void addExamPoints(int points){
//		examPoints += points;
//	}
//
//	void addProjectPoints(int points){
//		projectPoints += points;
//	}

	void addPoints(int points, String type){
		if(type.equals("assignmentPoints")){
			assignmentPoints += points;
		} else if(type.equals("examPoints")){
			examPoints += points;
		} else if(type.equals("projectPoints")){
			projectPoints += points;
		} else {
			System.out.println("Invalid type");
		}
	}

	int getTotal(){
		return assignmentPoints + examPoints + projectPoints;
	}

	int getGrade(){
		if(getTotal() < 51){
			return -3;
		} else if(getTotal() < 71){
			return 0;
		} else if(getTotal() < 86){
			return 7;
		} else{
			return 12;
		}
	}

	void printTotal(){
		System.out.println("Total score: " + getTotal());
		System.out.println("Final grade: " + getGrade());
	}
}
