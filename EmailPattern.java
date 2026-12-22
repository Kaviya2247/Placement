package practice;

import java.util.Scanner;

public class EmailPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String e=sc.next();
		if(e.matches("^[a-z0-9.+_-]+@[a-z]+\\.[a-z]{2,}$")) {
			System.out.println("Email Pattern:"+true);
		}
		else {
			System.out.println("Email Pattern :"+false);
		}
		sc.close();

	}

}
