package practice;
import java.util.Scanner;
public class OnlyNumInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		if(s.matches("[0-9]+")) {
			System.out.println("Only numbers");
			
		}
		else {
			System.out.println("Not only numbers is present");

		}
		sc.close();

	}

}
