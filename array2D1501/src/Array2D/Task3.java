package Array2D;

import java.util.Scanner;

public class Task3 {
	//check identify matrix
	 public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();

	        int[][] arr = new int[n][n];
	        
	        for (int r = 0; r < n; r++) {
	            for (int c = 0; c < n; c++) {
	                arr[r][c] = sc.nextInt();
	            }
	        }

	        boolean isIdentity = true;

	        for (int r = 0; r < n; r++) {
	            for (int c = 0; c < n; c++) {
	                if (r == c && arr[r][c] != 1) {
	                    isIdentity = false;
	                } 
	                else if (r != c && arr[r][c] != 0) {
	                    isIdentity = false;
	                }
	            }
	        }
	        if (isIdentity)
	            System.out.println("Yes");
	        else
	            System.out.println("No");

	        sc.close();
	    }   
}