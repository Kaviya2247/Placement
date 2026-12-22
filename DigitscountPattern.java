package practice;

import java.util.Scanner;

public class DigitscountPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int c=0;
		for(int i=0;i<s.length();i++) {
			String ch=String.valueOf(s.charAt(i));
			if(ch.matches("[0-9]+")) {
				c++;
			}
		}
		System.out.println("Count: "+c);
		sc.close();

	}

}
