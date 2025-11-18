package controlflowstatement;

public class Switch_caseQ5 {

	public static void main(String[] args) {

		String grade = "A";

		switch (grade) {
		case "A":
			System.out.println("Excellent");
			break;
		case "B":
			System.out.println("Good");
			break;
		case "C":
			System.out.println("Average");
			break;
		case "D":
			System.out.println("Poor");
			break;
		case "F":
			System.out.println("Fail");
			break;
		default:
			System.out.println("Invalid Operation...!");

		}

	}

}
