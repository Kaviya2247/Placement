package practice;

import java.util.Scanner;

public class DiagonalSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] a=new int[r][c];
        for(int i=0;i<r;i++) {
        	for(int j=0;j<c;j++) {
        		a[i][j]=sc.nextInt();
        	}
        }
        int sum1=0;
    	int sum2=0;	
        
        if(r==c) {
        	for(int i=0;i<r;i++) {
            	for(int j=0;j<c;j++) {
            		if(i==j) {
            			sum1+=a[i][j];
            		}
            		else if((i+j)==c-1 ) {
            			sum2+=a[i][j];
            		}
            	}	
            }
        	System.out.println("Diagonal Sum1 : "+sum1 );
            System.out.println("Diagonal Sum2 : "+sum2 );
        }
        else {
        	System.out.println("No diagonal");
        }
        
  
        sc.close();

	}

}
