package practice;

import java.util.Scanner;

public class SecLargeSmall {

	public static void main(String[] args) {
		 Scanner sc=new Scanner(System.in);
	        int n=sc.nextInt();
	        int[] a=new int[n];
	        for(int i=0;i<n;i++) {
	        	a[i]=sc.nextInt();
	        	
	        }
	        int max=a[0];
	        int secmax=a[0];
	        int min=a[0];
	        int secmin=a[0];
	        for(int i=0;i<n;i++) {
	        	if(a[i]>max) {
	        		secmax=max;
	        		max=a[i];
	        	}
	        	else if(a[i]>secmax && a[i]<max) {
	        		secmax=a[i];
	        	}
	        }
	        for(int i=0;i<n;i++) {
	        	if(a[i]<min) {
	        		secmin=min;
	        		min=a[i];
	        	}
	        	else if(a[i]<secmin && a[i]>min) {
	        		secmin=a[i];
	        	}
	        }
	        System.out.println("Largest : "+max );
	        System.out.println("Second Largest : "+secmax );
	        System.out.println("Smallest : "+min );
	        System.out.println("Second Smallest : "+secmin );
	        
	        sc.close();
	}

}
