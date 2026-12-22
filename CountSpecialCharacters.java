package practice;

import java.util.Scanner;
public class CountSpecialCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		int c=0;
		for(int i=0;i<s.length();i++) {
			String ch=String.valueOf(s.charAt(i));
			if(ch.matches("[^a-zA-z0-9\\s]")) {
				c++;
			}
			
			
		}
		System.out.println("Count:"+c);
		sc.close();

	}

}
