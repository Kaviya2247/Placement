package practice;

import java.util.Scanner;

public class MobilePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String t=sc.next();
		if(t.matches("^[6-9][0-9]{9}$")) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
		sc.close();

	}
	

}
