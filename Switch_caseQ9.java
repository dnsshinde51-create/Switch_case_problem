package controlflowstatement;

public class Switch_caseQ9 {

	public static void main(String[] args) {

		String electrcity_Unit = "2 unit";

		switch (electrcity_Unit) {
		case "1 unit":
			System.out.println("Its a Domestic Unit...!");
			break;
		case "2 unit":
			System.out.println("Its a Commercial Unit...!");
			break;
		case "3 unit":
			System.out.println("Its a Industrial Unit...!");
			break;
		case "4 unit":
			System.out.println("Its a Hospital Unit...!");
			break;
		default:
			System.out.println("Invalid Unit...!");
		}

	}

}
