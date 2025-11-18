package controlflowstatement;

public class Switch_case_Q1 {

	public static void main(String[] args) {

		String season = "Winter";

		switch (season) {
		case "Winter":
			System.out.println("THIS SEASON INCLUDES JANUARY , FEB , MARCH");
			break;
		case "Summer":
			System.out.println("THIS SEASON INCLUDES APRIL , MAY , JUNE");
			break;
		case "Monsoon":
			System.out.println("THIS SEASON INCLUDES JULY , AUGUST , SEPTEMBER");
			break;
		case "Autumn":
			System.out.println("THIS SEASON INCLUDES OCTOBER , NOVEMBER , DECEMBER");

		default:
			System.out.println("THIS SEASON IS NOT VALID");
		}
	}

}
