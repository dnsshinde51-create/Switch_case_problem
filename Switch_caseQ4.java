package controlflowstatement;

public class Switch_caseQ4 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;

		int operation = 1; // 1 = + , 2 = - , 3 =* , 4 = /

		switch (operation) {
		case 1:
			System.out.println(a+b);
			break;
		case 2:
			System.out.println(a-b);
			break;
		case 3:
			System.out.println(a*b);
			break;
		case 4:
			System.out.println(a/b);
			break;
		default:
			System.out.println("Invalid Operation...!");

		}
	}

}
