package practice;

import java.util.Scanner;

public class OnlyAlphabetsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		if(s.matches("[a-zA-z]+")) {
			System.out.println("Only alphabets");
			
		}
		else {
			System.out.println("Not only alphabets is present");

		}
		sc.close();

	}

}
